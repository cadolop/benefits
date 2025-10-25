SELECT
  ft.SEGMEN       AS segmento,
  trim(s.DESCRP)  AS descripcion,
  s.FECINI        AS fecha_inicial,
  s.FECFIN        AS fecha_final,
  trim(s.ESTADO)  AS estado
 FROM
  starje.FT019A ft JOIN starje.FTC19 s ON ft.segmen = s.SEGMEN
 WHERE
  ft.TRDOCI = :DOCUMENT_NUMBER AND
  s.FECFIN >= ':START_DATE'