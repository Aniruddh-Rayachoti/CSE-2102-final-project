export function score(current, correct) {
    return {
        score: current.score + correct,
        count: current.count + 1
    };
}