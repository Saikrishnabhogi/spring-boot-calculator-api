async function calculate(operation) {

    const a = document.getElementById("a").value;
    const b = document.getElementById("b").value;

    const resultElement =
        document.getElementById("result");

    // Frontend Validation
    if (a.trim() === "") {
        resultElement.className = "error";
        resultElement.innerText =
            "First number is required";
        return;
    }

    if (b.trim() === "") {
        resultElement.className = "error";
        resultElement.innerText =
            "Second number is required";
        return;
    }

    try {

        const response = await fetch("/" + operation, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                a: Number(a),
                b: Number(b)
            })
        });

        const data = await response.json();

        if (!response.ok) {

            resultElement.className = "error";

            resultElement.innerText =
                "Error: " + data.message;

            return;
        }

        resultElement.className = "success";

        resultElement.innerText =
            "Result: " + data.result;

        document.getElementById("a").value = "";
        document.getElementById("b").value = "";

    } catch (error) {

        resultElement.className = "error";

        resultElement.innerText =
            "Something went wrong";

        console.error(error);
    }
}