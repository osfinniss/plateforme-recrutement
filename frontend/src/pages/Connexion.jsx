import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";

function Connexion() {
  const [email, setEmail] = useState("");
  const [motDePasse, setMotDePasse] = useState("");
  const [erreur, setErreur] = useState("");

  const navigate = useNavigate();

  const seConnecter = async (e) => {
    e.preventDefault();
    setErreur("");

    try {
      const response = await fetch("http://localhost:8080/api/auth/login", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          email: email,
          motDePasse: motDePasse,
        }),
      });

      if (!response.ok) {
        throw new Error("Email ou mot de passe incorrect");
      }

      const utilisateur = await response.json();

      // Pour notre MVP, on garde l'utilisateur connecté dans le navigateur
      localStorage.setItem(
        "utilisateur",
        JSON.stringify(utilisateur)
      );

      navigate("/");
    } catch (error) {
      setErreur(error.message);
    }
  };

  return (
    <div className="connexion-page">

      <div className="connexion-card">

        <Link to="/" className="retour">
          ← Retour
        </Link>

        <h1>Connexion</h1>

        <p>Connectez-vous à votre compte JobPortal</p>

        <form onSubmit={seConnecter}>

          <label>Email</label>

          <input
            type="email"
            placeholder="exemple@email.com"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
          />

          <label>Mot de passe</label>

          <input
            type="password"
            placeholder="Votre mot de passe"
            value={motDePasse}
            onChange={(e) => setMotDePasse(e.target.value)}
            required
          />

          {erreur && (
            <p className="erreur">
              {erreur}
            </p>
          )}

          <button type="submit">
            Se connecter
          </button>

        </form>

      </div>

    </div>
  );
}

export default Connexion;