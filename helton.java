// Dark Mode
const darkModeBtn = document.getElementById('darkModeBtn');
let isDark = false;

darkModeBtn.addEventListener('click', () => {
    isDark = !isDark;
    document.body.classList.toggle('dark');
    darkModeBtn.textContent = isDark ? '☀️' : '🌙';
});

// Quiz
const questions = [
    {
        question: "Qual é a principal vantagem do uso de drones na agricultura?",
        options: ["Aumentar o uso de agrotóxicos", "Monitorar lavouras com precisão e reduzir desperdícios", "Substituir completamente os agricultores", "Aumentar o preço dos alimentos"],
        correct: 1
    },
    {
        question: "O que significa agricultura de precisão?",
        options: ["Plantar tudo igual em toda a área", "Usar tecnologia para tratar cada parte da lavoura conforme sua necessidade", "Usar só adubo orgânico", "Plantar sem irrigação"],
        correct: 1
    },
    {
        question: "Qual prática ajuda a preservar o solo?",
        options: ["Queima de palha", "Monocultura contínua", "Rotação de culturas", "Desmatamento"],
        correct: 2
    }
];

let currentQuestion = 0;
let score = 0;

function loadQuestion() {
    const q = questions[currentQuestion];
    document.getElementById('question-text').textContent = q.question;
    
    const optionsDiv = document.getElementById('options');
    optionsDiv.innerHTML = '';
    
    q.options.forEach((option, index) => {
        const btn = document.createElement('button');
        btn.textContent = option;
        btn.onclick = () => checkAnswer(index);
        optionsDiv.appendChild(btn);
    });
}

function checkAnswer(selected) {
    if (selected === questions[currentQuestion].correct) {
        score++;
    }
    currentQuestion++;
    
    if (currentQuestion < questions.length) {
        loadQuestion();
    } else {
        showResult();
    }
}

function showResult() {
    document.getElementById('question-container').classList.add('hidden');
    const result = document.getElementById('result');
    result.classList.remove('hidden');
    
    const percentage = Math.round((score / questions.length) * 100);
    document.getElementById('score-text').innerHTML = `
        Você acertou <strong>${score}</strong> de <strong>${questions.length}</strong> perguntas!<br>
        <span style="font-size:1.4rem">${percentage >= 80 ? '🌟 Parabéns! Você é um defensor do agro sustentável!' : percentage >= 50 ? 'Bom trabalho! Continue aprendendo!' : 'Que tal aprender mais sobre sustentabilidade?'}</span>
    `;
}

function restartQuiz() {
    currentQuestion = 0;
    score = 0;
    document.getElementById('question-container').classList.remove('hidden');
    document.getElementById('result').classList.add('hidden');
    loadQuestion();
}

// Simulador
function calcularIrrigacao() {
    const area = parseFloat(document.getElementById('area').value);
    const fator = parseFloat(document.getElementById('cultura').value);
    
    const consumoDiario = (area * fator * 800).toFixed(0); // litros por dia aproximado
    const economia = Math.round(consumoDiario * 0.35); // 35% de economia com irrigação inteligente
    
    document.getElementById('sim-result').innerHTML = `
        Consumo estimado sem tecnologia: <strong>${consumoDiario} litros/dia</strong><br><br>
        Com irrigação inteligente você economizaria aproximadamente <strong>${economia} litros/dia</strong> 💧<br><br>
        <strong>Impacto:</strong> Isso equivale a economizar água para abastecer ${Math.round(economia / 150)} pessoas por dia!
    `;
    document.getElementById('resultado-simulador').classList.remove('hidden');
}

// Formulário
document.getElementById('contact-form').addEventListener('submit', function(e) {
    e.preventDefault();
    alert('Mensagem enviada com sucesso! 🌱 (Simulação - Obrigado por participar do AgroVerde)');
    this.reset();
});

// Inicialização
window.onload = () => {
    loadQuestion();
    
    // Smooth scroll para links internos
    document.querySelectorAll('a[href^="#"]').forEach(anchor => {
        anchor.addEventListener('click', function(e) {
            if (this.getAttribute('href') !== '#') {
                e.preventDefault();
                document.querySelector(this.getAttribute('href')).scrollIntoView({
                    behavior: 'smooth'
                });
            }
        });
    });
};