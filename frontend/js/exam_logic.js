const examId = localStorage.getItem('examId');
const questionsArea = document.getElementById('questionsArea');

async function loadQuiz() {
    try {
        const response = await fetch(`http://localhost:8080/api/exams/${examId}`, {
            headers: getAuthHeaders()
        });
        const exam = await response.json();

        document.getElementById('examTitle').innerText = exam.title;
        renderQuestions(exam.questions);
    } catch (e) {
        console.error('Failed to load quiz:', e);
        questionsArea.innerHTML = '<div class="alert alert-danger">Failed to load exam questions.</div>';
    }
}

function renderQuestions(questions) {
    if (!questions || questions.length === 0) {
        questionsArea.innerHTML = '<p class="text-muted">No questions available for this exam.</p>';
        return;
    }

    questionsArea.innerHTML = '';
    questions.forEach((q, idx) => {
        const qDiv = document.createElement('div');
        qDiv.className = 'mb-4 p-3 border-bottom';
        qDiv.innerHTML = `
            <h5>${idx + 1}. ${q.text}</h5>
            <div class="mt-2 ms-3">
                ${q.options.map((opt, oIdx) => `
                    <div class="form-check mb-2">
                        <input class="form-check-input" type="radio" name="q-${q.id}" id="q-${q.id}-opt-${oIdx}">
                        <label class="form-check-label" for="q-${q.id}-opt-${oIdx}">
                            ${opt.text}
                        </label>
                    </div>
                `).join('')}
            </div>
        `;
        questionsArea.appendChild(qDiv);
    });
}

window.addEventListener('load', loadQuiz);
