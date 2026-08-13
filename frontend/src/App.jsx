import { useEffect, useState } from "react";
import { Routes, Route, Link } from "react-router-dom";
import Connexion from "./pages/Connexion";
import OffreDetail from "./pages/OffreDetail";
import "./App.css";

function Accueil() {
  const [offres, setOffres] = useState([]);

  const [utilisateur, setUtilisateur] = useState(() => {
    const utilisateurStocke = localStorage.getItem("utilisateur");

    return utilisateurStocke
      ? JSON.parse(utilisateurStocke)
      : null;
  });

  const seDeconnecter = () => {
    localStorage.removeItem("utilisateur");
    setUtilisateur(null);
  };

  useEffect(() => {
    fetch("http://localhost:8080/api/offres")
      .then((response) => response.json())
      .then((data) => setOffres(data))
      .catch((error) => console.error("Erreur :", error));
  }, []);

  return (
    <>
      <header className="navbar">
        <h1>JobPortal</h1>

        <nav>
          <Link to="/">Accueil</Link>
          <a href="#offres">Offres</a>

          {utilisateur ? (
            <>
              <span>
                Bonjour {utilisateur.prenom}
              </span>

              <button onClick={seDeconnecter}>
                Déconnexion
              </button>
            </>
          ) : (
            <>
              <Link to="/connexion">Connexion</Link>
              <button>S'inscrire</button>
            </>
          )}
        </nav>
      </header>

      <main>
        <section className="hero">
          <h2>Trouvez l'emploi qui vous correspond</h2>
          <p>
            Découvrez les offres disponibles et trouvez votre prochain poste.
          </p>
        </section>

        <section className="offres-section" id="offres">
          <h2>Offres d'emploi</h2>

          <div className="offres-grid">
            {offres.map((offre) => (
              <div className="offre-card" key={offre.id}>

                <h3>{offre.titre}</h3>

                <p className="entreprise">
                  {offre.entreprise}
                </p>

                <p>{offre.description}</p>

                <p className="localisation">
                  📍 {offre.localisation}
                </p>

                <Link to={`/offres/${offre.id}`}>
                  <button>Voir l'offre</button>
                </Link>

              </div>
            ))}
          </div>
        </section>
      </main>
    </>
  );
}

function App() {
  return (
    <Routes>
      <Route path="/" element={<Accueil />} />
      <Route path="/offres/:id" element={<OffreDetail />} />
      <Route path="/connexion" element={<Connexion />} />
    </Routes>
  );
}

export default App;