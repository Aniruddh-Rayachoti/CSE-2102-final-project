import React from 'react';
import quizPageStyle from '../QuizPageStyle';

import my_state from './my_state';

import  my_questions from '../model/questions 2.json';

import { score } from '../controller/controller';

class Quiz extends React.Component {

    state = {
        score: 0,
        count: 0
    };
    
    answer = (isCorrect) => {
        this.setState((current) => score(current, isCorrect));
        alert(isCorrect ? "You are correct!" : "Sorry - not correct");
    }

    handleSubmit = () => {
        my_state.my_score = this.state.score;
        my_state.my_count = this.state.count;
        
        alert("Total score: " + this.state.score + "/" + this.state.count);
    }
    
    render() {
        return(
           <div style={quizPageStyle}>
            <h1>My Questions</h1>
                {my_questions.map((quest) => (
                <div id="outer-div"> 
                    <h2>{quest["question"]}</h2>
                        {quest["answers"].map((ans) => (
                            <div id="mid-div">
                                <label>
                                <input  
                                        type = "radio"
                                        name = { quest["id"] }
                                        key = { quest["id"] }
                                        onClick = { () => this.answer(ans["isCorrect"]) }
                                        value = { ans["isCorrect"] } /> 
                                    { ans["answer"] }
                                </label> 
                                <br />
                            </div>
                        ))}
                    
                </div>
                ))}
                 <br />
                <button onClick={this.handleSubmit} >Done</button>
        </div>
        );
    }
}

export default Quiz;