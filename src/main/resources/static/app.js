async function calculate(operation) {

    try {

        const a = document.getElementById("a").value;
        const b = document.getElementById("b").value;

        const resultElement =
            document.getElementById("result");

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

        const resultElement =
            document.getElementById("result");

        resultElement.className = "error";

        resultElement.innerText =
            "Something went wrong";

        console.error(error);
    }
}