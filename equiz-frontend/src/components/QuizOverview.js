import { LogOut, CheckCircle, Circle } from 'lucide-react';

const QuizOverview = ({
  quizOverview,
  handleLogout,
}) => (
  <div className="min-h-screen bg-gradient-to-br from-green-50 to-emerald-100 p-4">
    <div className="max-w-4xl mx-auto">
      <div className="bg-white rounded-2xl shadow-xl p-8">
        <div className="flex justify-between items-center mb-8">
          <div>
            <h1 className="text-3xl font-bold text-gray-900 mb-2">
              {quizOverview.createQuizDTO.quizName} - Overview
            </h1>
            <p className="text-gray-600">
              User: {quizOverview.userName} ({quizOverview.email})
            </p>
          </div>
          <button
            onClick={handleLogout}
            className="flex items-center gap-2 bg-gray-100 text-gray-700 px-4 py-2 rounded-lg hover:bg-gray-200 transition-colors"
          >
            <LogOut className="w-4 h-4" />
            Logout
          </button>
        </div>
        <div className="space-y-6">
          {quizOverview.questionResponse.map((q, idx) => (
            <div key={q.questionId} className="p-6 border border-gray-200 rounded-xl">
              <h3 className="font-semibold text-gray-900 mb-3">
                {idx + 1}. {q.question}
              </h3>
              {q.optionDTOList && q.optionDTOList.length > 0 ? (
                <div className="flex items-center gap-2 text-green-700">
                  <CheckCircle className="w-5 h-5" />
                  <span className="font-medium">{q.optionDTOList[0].text}</span>
                </div>
              ) : (
                <div className="flex items-center gap-2 text-gray-500">
                  <Circle className="w-5 h-5" />
                  <span>Not answered</span>
                </div>
              )}
            </div>
          ))}
        </div>
        
      </div>
    </div>
  </div>
);

export default QuizOverview;