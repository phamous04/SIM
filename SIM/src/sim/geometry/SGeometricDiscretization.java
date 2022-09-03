/**
 * 
 */
package sim.geometry;

import java.util.ArrayList;
import java.util.List;

import sim.exception.SNoImplementationException;
import sim.exception.SRuntimeException;
import sim.math.SVector3d;

/**
 * <p>
 * La classe <b>SGeometricDiscretization</b> possède des outils permettant de discrétiser une géométrie. 
 * Elle permet entre autre de représenter une géométrie à l'aide de plusieurs points.
 * </p>
 * 
 * @author Simon Vézina
 * @since 2017-06-06
 * @version 2018-09-05 (labo - La loi de Coulomb v1.1)
 */
public class SGeometricDiscretization {

  /**
   * Méthode permettant de discrétiser une ligne situé le long de l'axe x positif en une multitude de points tous équitablement espacés.
   * 
   * @param size La longueur de la ligne.
   * @param N Le nombre de points le long de la ligne.
   * @return La liste des points composant la ligne.
   * @throws SRuntimeException Si la taille de la ligne est négatif.
   * @throws SRuntimeException Si le nombre de particules N est inférieur à 2.
   */
  public static List<SVector3d> positiveLineXDiscretization(double size, int N) throws SRuntimeException
  {
    // Vérification des données.
    if(size < 0)
      throw new SRuntimeException("Erreur SGeometricDiscretization 001 : La taille d'un ligne size = " + size + " doit être positive.");
    
    if(N < 2)
      throw new SRuntimeException("Erreur SGeometricDiscretization 002 : Le nombre de points N = " + N + " pour définir une ligne doit contenir un minimum de 2 points.");
    
    // Allocation de la mémoire de la liste.
    List<SVector3d> list = new ArrayList<SVector3d>();
    
    throw new SNoImplementationException("La méthode n'a pas été implémentée.");
  }
      
  /**
   * Méthode permettant de discrétiser un carré situé dans le plan positif xy en une multitude de points tous équitablement espacés.
   * 
   * @param size La taille du carré.
   * @param N Le nombre de points par dimension du carré.
   * @return Le tableau des points composant le carré.
   * @throws SRuntimeException Si la taille du carré est négatif.
   * @throws SRuntimeException Si le nombre de particules N est inférieur à 2.
   */
  public static List<SVector3d> positiveSquareXYDiscretization(double size, int N) throws SRuntimeException
  {
    // Vérification des données.
    if(size < 0)
      throw new SRuntimeException("Erreur SGeometricDiscretization 003 : La taille d'un ligne size = " + size + " doit être positive.");
    
    if(N < 2)
      throw new SRuntimeException("Erreur SGeometricDiscretization 004 : Le nombre de points N = " + N + " pour définir un côté du carré doit contenir un minimum de 2 points.");
    
    // Allocation de la mémoire de la liste.
    List<SVector3d> list = new ArrayList<SVector3d>();
    
    throw new SNoImplementationException("La méthode n'a pas été implémentée.");
  }
  
}// fin de la classe SGeometricDiscretization
