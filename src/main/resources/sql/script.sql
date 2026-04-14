SELECT mv.marque, mv.modele, SUM(v.quantite) AS nbre_pieces_vendus
FROM Modele_voiture mv
         JOIN Piece_auto pa ON pa.id_modele_voiture = mv.id
         JOIN Vente v ON v.id_piece_auto = pa.id
GROUP BY mv.marque, mv.modele
ORDER BY mv.marque, mv.modele;


SELECT
    SUM(CASE WHEN mv.marque = 'KIA' THEN v.quantite ELSE 0 END) AS nbre_piece_kia,
    SUM(CASE WHEN mv.marque = 'DAEWOO' THEN v.quantite ELSE 0 END) AS nbre_piece_daewoo
FROM Modele_voiture mv
         JOIN Piece_auto pa ON pa.id_modele_voiture = mv.id
         JOIN Vente v ON v.id_piece_auto = pa.id;


SELECT
    mv.marque,
    ROUND(SUM(v.quantite) * 100.0 /
          (SELECT SUM(quantite)
           FROM Vente
           WHERE date < '2026-01-01'),2) AS pourcentage
FROM Modele_voiture mv
         JOIN Piece_auto pa ON pa.id_modele_voiture = mv.id
         JOIN Vente v ON v.id_piece_auto = pa.id
WHERE v.date < '2026-01-01'
GROUP BY mv.marque;