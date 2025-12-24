package com.example.demo.services;

import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Pelicula;
import com.example.demo.repository.IPeliculaRepository;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

@Service
public class PeliculaService {

	@Autowired
	private IPeliculaRepository repoPelicula;

	public List<Pelicula> listarPeliculas() {
		return repoPelicula.findAll();
	}

	public Pelicula obtenerPeliculaPorId(int id) {
		return repoPelicula.findById(id).orElse(null);
	}

	public Pelicula agregarPelicula(Pelicula pelicula) {
		return repoPelicula.save(pelicula);
	}

	public void eliminarPelicula(int id) {
		repoPelicula.deleteById(id);
	}

	public Pelicula actualizarPelicula(Pelicula pelicula) {
		return repoPelicula.save(pelicula);
	}
	
	public List<Pelicula> listarPeliculasPorIdioma(String idiomaPelicula) {
		return repoPelicula.findByIdiomaPelicula(idiomaPelicula);
	}
	
	/*--------------------------------------------------------------------*/

    public byte[] exportarPeliculasPDF() throws Exception {
        List<Pelicula> peliculas = listarPeliculas();

        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, out);
        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, BaseColor.BLACK);
        Paragraph title = new Paragraph("Listado de Películas", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(20f);
        document.add(title);

        PdfPTable table = new PdfPTable(6);
        table.setWidthPercentage(100);

        Stream.of("Nombre", "Director", "Género", "Duración", "Idioma", "Clasificación")
              .forEach(headerTitle -> {
                  PdfPCell header = new PdfPCell();
                  header.setBackgroundColor(BaseColor.LIGHT_GRAY);
                  header.setPhrase(new Phrase(headerTitle));
                  table.addCell(header);
              });

        for (Pelicula p : peliculas) {
            table.addCell(p.getNombrepelicula());
            table.addCell(p.getDirectorpelicula());
            table.addCell(p.getGeneropelicula());
            table.addCell(p.getDuracionpelicula());
            table.addCell(p.getIdiomapelicula());
            table.addCell(p.getClasificacionpelicula());
        }

        document.add(table);
        document.close();
        return out.toByteArray();
    }
	
}
