import  { useState, useEffect } from 'react';
import AuthForm from './components/AuthForm';
import Quiz from './components/Quiz';
import QuizOverview from './components/QuizOverview';
import dummyQuiz from './sampledata/question.json';
import { CheckCircle } from 'lucide-react';

const API_BASE = "http://localhost:8080/api";

const DUMMY_USER = {
  email: "dummy@example.com",
  password: "password123",
  username: "Dummy User",
  roles: ["USER"]
};

const App = () => {
  
  const [currentUser, setCurrentUser] = useState(null);
  const [authMode, setAuthMode] = useState('login');
  const [authForm, setAuthForm] = useState({ email: '', password: '', username: '' });
  const [authError, setAuthError] = useState('');


  const [quizData, setQuizData] = useState({ title: "Weekly Employee Engagement Quiz", questions: [] });
  const [answers, setAnswers] = useState({});
  const [currentQuestionIndex, setCurrentQuestionIndex] = useState(0);
  const [currentQuestionCount, setCurrentQuestionCount] = useState(0);
  const [quizCompleted, setQuizCompleted] = useState(false);
  
 
  const [showOverview, setShowOverview] = useState(false);
  const [quizOverview, setQuizOverview] = useState(null);
  const [dummyOverview, setDummyOverview] = useState(null);
  
  // Fetch all questions on login
  useEffect(() => {
    if (currentUser) {
      const basicAuth = btoa(`${authForm.email}:${authForm.password}`);
      fetch(`${API_BASE}/question/all`, {
        headers: {
          'Authorization': `Basic ${basicAuth}`,
          'Content-Type': 'application/json'
        }
      })
        .then(res => {
        if (!res.ok) throw new Error('API down');
        return res.json();
      })
        .then(data => {
          setQuizData({
            title: "Weekly Employee Engagement Quiz",
            questions: data.map(q => ({
              id: q.questionId,
              text: q.question,
              options: q.optionDTOList.map(opt => ({
                id: opt.optionId,
                text: opt.text,
                nextQuestionId: opt.nextquestionid
              }))
            }))
          });
        }).catch(() => {
        setQuizData(dummyQuiz);
      });
    }
  }, [currentUser, authForm.email, authForm.password]);

  // Fetch quiz overview
  useEffect(() => { 
    if (quizCompleted && currentUser) {
      const basicAuth = btoa(`${authForm.email}:${authForm.password}`);
      fetch(`${API_BASE}/result/summary`, {
        headers: {
          'Authorization': `Basic ${basicAuth}`,
          'Content-Type': 'application/json'
        }
      })
        .then(res => {
          if (!res.ok) throw new Error('API down');
          return res.json();
        })
        .then(data => {
          setQuizOverview(data);
          setDummyOverview(null);
        })
        .catch(() => {
          
          const questionResponse = quizData.questions
            .filter(q => answers[q.id])
            .map(q => {
              const selectedOption = q.options.find(opt => opt.id === answers[q.id]);
              return {
                questionId: q.id,
                question: q.text,
                optionDTOList: selectedOption
                  ? [{
                      optionId: selectedOption.id,
                      text: selectedOption.text,
                      nextquestionid: selectedOption.nextQuestionId || 0
                    }]
                  : []
              };
            });
          setDummyOverview({
            email: currentUser.email,
            userName: currentUser.username,
            createQuizDTO: {
              quizName: quizData.title,
              totalQuestions: quizData.questions.length
            },
            questionResponse
          });
          setQuizOverview(null);
        });
    }
  }, [quizCompleted, showOverview, currentUser, authForm.email, authForm.password , quizData, answers]);

  // Auth handler
  const handleAuth = async (e) => {
    e.preventDefault();
    setAuthError('');
    if (authMode === 'login') {
        try {
      const res = await fetch(`${API_BASE}/account/signin`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ email: authForm.email, password: authForm.password })
      });
      if (!res.ok) throw new Error('API down');
      const data = await res.json();
      if (data.success) {
        setCurrentUser({ email: authForm.email, username: data.username, roles: data.roles });
        setAuthForm({ email: authForm.email, password: authForm.password, username: data.username });
      } else {
        setAuthError(data.message || 'Invalid email or password');
      }
    } catch (err) {
      
      if (
        authForm.email === DUMMY_USER.email &&
        authForm.password === DUMMY_USER.password
      ) {
        setCurrentUser({
          email: DUMMY_USER.email,
          username: DUMMY_USER.username,
          roles: DUMMY_USER.roles
        });
        setAuthForm({
          email: DUMMY_USER.email,
          password: DUMMY_USER.password,
          username: DUMMY_USER.username
        });
      } else { 
        setAuthError('API down or invalid credentials');
      }
    }
    } else {
      if (!authForm.username) {
        setAuthError('Username is required');
        return;
      }
      if (authForm.password.length < 6) {
        setAuthError('Password must be at least 6 characters');
        return;
      }
      const res = await fetch(`${API_BASE}/account/create`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          username: authForm.username,
          email: authForm.email,
          password: authForm.password
        })
      });
      const data = await res.json();
      if (res.ok) {
        setAuthMode('login');
        setAuthError('Account created! Please sign in.');
      } else {
        setAuthError(data.message || 'Registration failed');
      }
    }
  };

  // Logout handler
  const handleLogout = () => {
    setAuthForm({ email: '', password: '', username: '' });
    setCurrentUser(null);
    setAnswers({});
    setCurrentQuestionIndex(0);
    setCurrentQuestionCount(0);
    setQuizCompleted(false);
    setShowOverview(false);
    setQuizOverview(null);
  };


  if (!currentUser) {
    return (
      <AuthForm
        authMode={authMode}
        setAuthMode={setAuthMode}
        authForm={authForm}
        setAuthForm={setAuthForm}
        authError={authError}
        handleAuth={handleAuth}
      />
    );
  }

   
  if (quizCompleted) {
    return (
      <div className="min-h-screen bg-gradient-to-br from-green-50 to-emerald-100 flex items-center justify-center p-4">
        <div className="bg-white rounded-2xl shadow-xl p-8 w-full max-w-md text-center">
          <div className="bg-green-100 w-16 h-16 rounded-full flex items-center justify-center mx-auto mb-6">
            <CheckCircle className="w-8 h-8 text-green-600" />
          </div>
          
          <h2 className="text-2xl font-bold text-gray-900 mb-4">Quiz Completed!</h2>
          <p className="text-gray-600 mb-8">
            Thank you for completing the quiz. Your responses have been recorded.
          </p>

          <div className="space-y-4">
            <button
              onClick={() => {
                 setShowOverview(true);
                 setQuizCompleted(false);
              }}
              className="w-full bg-indigo-600 text-white py-3 px-6 rounded-lg hover:bg-indigo-700 transition-colors font-medium"
            >
              View Overview
            </button>
          </div>
        </div>
      </div>
    );
  }

  if (showOverview && (quizOverview || dummyOverview)) {
    return (
      <QuizOverview
        quizOverview={quizOverview || dummyOverview}
        handleLogout={handleLogout}
      />
    );
  }

  return (
    <Quiz
      quizData={quizData}
      answers={answers}
      setAnswers={setAnswers}
      currentQuestionIndex={currentQuestionIndex}
      setCurrentQuestionIndex={setCurrentQuestionIndex}
      currentQuestionCount={currentQuestionCount}
      setCurrentQuestionCount={setCurrentQuestionCount}
      quizCompleted={quizCompleted}
      setQuizCompleted={setQuizCompleted}
      currentUser={currentUser}
      handleLogout={handleLogout}
      authForm={authForm}
    />
  );
};

export default App;