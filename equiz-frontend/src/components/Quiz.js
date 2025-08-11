import { LogOut, ArrowRight } from 'lucide-react';

const Quiz = ({
  quizData,
  answers,
  setAnswers,
  currentQuestionIndex,
  setCurrentQuestionIndex,
  currentQuestionCount,
  setCurrentQuestionCount,
  quizCompleted,
  setQuizCompleted,
  currentUser,
  handleLogout,
  authForm,
}) => {
  const currentQuestion = quizData.questions[currentQuestionIndex];
  const isAnswered = currentQuestion && answers[currentQuestion.id];
  const progress = quizData.questions.length
    ? ((currentQuestionCount + 1) / quizData.questions.length) * 100
    : 0;


  const handleAnswer = (questionId, option) => {
    setAnswers({ ...answers, [questionId]: option.id });
  };

  const nextQuestion = async () => {
    const basicAuth = btoa(`${authForm.email}:${authForm.password}`);
    
    try {
    const res = await fetch(
      `http://localhost:8080/api/question/${currentQuestion.id}/response?userResponse=${answers[currentQuestion.id]}`,
      {
        method: 'POST',
        headers: {
          'Authorization': `Basic ${basicAuth}`,
          'Content-Type': 'application/json'
        }
      }
    );
    if (!res.ok) throw new Error('API down');
    } catch (err) {
      //Dummy data can be retrieved from answerstate
  }

    const selectedOption = currentQuestion.options.find(
      (opt) => opt.id === answers[currentQuestion.id]
    );
    if (selectedOption && selectedOption.nextQuestionId !== 0) {
      const nextIndex = quizData.questions.findIndex(
        (q) => q.id === selectedOption.nextQuestionId
      );
      if (nextIndex !== -1) {
        setCurrentQuestionIndex(nextIndex);
        setCurrentQuestionCount(currentQuestionCount + 1);
      }
    } else {
          setQuizCompleted(true);
    }
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 to-indigo-100 p-4">
      <div className="max-w-4xl mx-auto">
        <div className="bg-white rounded-2xl shadow-xl overflow-hidden">
        
          <div className="bg-indigo-600 text-white p-6">
            <div className="flex justify-between items-center mb-4">
              <div>
                <h1 className="text-2xl font-bold">{quizData.title}</h1>
                <p className="text-indigo-100">Welcome, {currentUser.email}</p>
              </div>
              <button
                onClick={handleLogout}
                className="flex items-center gap-2 bg-indigo-700 px-4 py-2 rounded-lg hover:bg-indigo-800 transition-colors"
              >
                <LogOut className="w-4 h-4" />
                Logout
              </button>
            </div>
            
            <div className="w-full bg-indigo-500 rounded-full h-2 mb-2">
              <div
                className="bg-white h-2 rounded-full transition-all duration-300"
                style={{ width: `${progress}%` }}
              />
            </div>
            <p className="text-indigo-100 text-sm">
              Question {currentQuestionCount + 1}
            </p>
          </div>

          
          <div className="p-8">
            {currentQuestion && (
              <>
                <h2 className="text-xl font-semibold text-gray-900 mb-6">
                  {currentQuestion.text}
                </h2>
                <div className="space-y-4 mb-8">
                  {currentQuestion.options.map((option, index) => (
                    <label
                      key={option.id}
                      className="flex items-center p-4 border-2 border-gray-200 rounded-lg hover:border-indigo-300 cursor-pointer transition-all"
                    >
                      <input
                        type="radio"
                        name={`question-${currentQuestion.id}`}
                        value={option.id}
                        checked={answers[currentQuestion.id] === option.id}
                        onChange={() => handleAnswer(currentQuestion.id, option)}
                        className="w-5 h-5 text-indigo-600 mr-4"
                      />
                      <span className="text-gray-700 font-medium">{option.text}</span>
                    </label>
                  ))}
                </div>
                
                <div className="flex justify-between items-center">
                  <button
                    onClick={nextQuestion}
                    disabled={!isAnswered}
                    className="flex items-center gap-2 px-6 py-3 bg-indigo-600 text-white rounded-lg hover:bg-indigo-700 transition-colors disabled:opacity-50 disabled:cursor-not-allowed"
                  >
                    {
                      (function() {
                        const selectedOption = currentQuestion.options.find(
                          (opt) => opt.id === answers[currentQuestion.id]
                        );
                        if (!selectedOption) return 'Next';
                        return selectedOption.nextQuestionId === 0 ? 'Complete' : 'Next';
                      })()
                    }
                    <ArrowRight className="w-4 h-4" />
                  </button>
                </div>
              </>
            )}
          </div>
        </div>
      </div>
    </div>
  );
};

export default Quiz;