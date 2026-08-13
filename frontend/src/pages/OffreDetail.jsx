import { useEffect, useState } from "react";
import { Link, useParams } from "react-router-dom";

function OffreDetail() {
  const { id } = useParams();
  const [offre, setOffre] = useState(null);

  useEffect(() => {
    fetch("http://localhost:8080/api/offres")
      .then((response) => response.json())
      .then((data) => {
        const offreTrouvee = data.find(
          (offre) => offre.id === Number(id)
        );

        setOffre(offreTrouvee);
      })
      .catch((error) => console.error("Erreur :", error));
  }, [id]);

  if (!offre) {
    return <p>Chargement de l'offre...</p>;
  }

  return (
    <div className="detail-page">

      <Link to="/" className="retour">
        ← Retour aux offres
      </Link>

      <div className="detail-card">

        <h1>{offre.titre}</h1>

        <h3>{offre.entreprise}</h3>

        <p>
          <strong>Localisation :</strong> {offre.localisation}
        </p>

        <h2>Description</h2>

        <p>{offre.description}</p>

        <button className="postuler-button">
          Postuler
        </button>

      </div>

    </div>
  );
}

export default OffreDetail;