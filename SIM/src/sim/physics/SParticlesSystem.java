/**
 * 
 */
package sim.physics;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import sim.exception.SConstructorException;
import sim.exception.SNoImplementationException;
import sim.exception.SRuntimeException;
import sim.geometry.SGeometricDiscretization;
import sim.math.SVector3d;
import sim.util.SAbstractReadableWriteable;
import sim.util.SBufferedReader;
import sim.util.SInitializationException;
import sim.util.SKeyWordDecoder;
import sim.util.SReadingException;
import sim.util.SStringUtil;

/**
 * La classe <b>SParticlesSystem</b> repr�sente un syst�me de particle.
 * 
 * @author Simon V�zina
 * @since 2017-05-31
 * @version 2017-09-20 (labo - La loi de Coulomb v1.1)
 */
public class SParticlesSystem extends SAbstractReadableWriteable {

  /**
   * La constante <b>KEYWORD_PARAMETER</b> correspond � un tableau contenant l'ensemble des mots cl�s 
   * � utiliser reconnus lors de la d�finition de l'objet par une lecture en fichier.
   */
  private static final String[] KEYWORD_PARAMETER = { SKeyWordDecoder.KW_PARTICLE };
  
  /**
   * La variable <b>particlesLi</b> repr�sente la liste des particules du syst�me.
   */
  private final List<SParticle> particles_list;
  
  //----------------
  // CONSTRUCTEUR //
  //----------------
  
  /**
   * Constructeur d'un syst�me de particule � partir d'un tableau de particule.
   * 
   * @param particles La tableau des particles.
   */
  public SParticlesSystem(SParticle ... particles)
  {
    // Cr�er la liste interne des particules du syst�me. 
    particles_list = new ArrayList<SParticle>();
    
    // Remplir la liste des particules.
    for(SParticle p : particles)
      particles_list.add(p);
  }
  
  /**
   * Constructeur d'un syst�me de particule � partir d'une liste de particule.
   * 
   * @param list La liste des particules.
   */
  public SParticlesSystem(List<SParticle> list)
  {
    // Cr�er la liste interne des particules du syst�me. 
    particles_list = new ArrayList<SParticle>();
    
    // Remplir la liste des particules.
    for(SParticle p : list)
      particles_list.add(p);
  }
  
  
  /**
   * Constructeur d'un syst�me de particule � partir de la lecture d'un fichier txt d�crivant une lise de particule.
   * 
   * @param file_name Le nom du fichier.
   * @throws SConstructorException S'il y a eu une erreur le de la construction de l'objet.
   */
  public SParticlesSystem(String file_name) throws SConstructorException
  {
    // Cr�er la liste interne des particules du syst�me. 
    particles_list = new ArrayList<SParticle>();
    
    try{
      read(file_name);
    }catch(FileNotFoundException e){
      throw new SConstructorException("Erreur SParticlesSystem 001 : Le fichier " + file_name + " n'a pas �t� trouv�.", e);
    }catch(IOException e){
      throw new SConstructorException("Erreur SParticlesSystem 002 : Une erreur de type I/O s'est produite lors de l'analyse du fichier " + file_name + ".", e);
    }
  }
  
  //-----------
  // M�THODE //
  //-----------
  
  /**
   * M�thode pour obtenir le nombre de particules dans le syst�me.
   * 
   * @return Le nombre de particules dans le syst�me.
   */
  public int getNbParticles()
  {
    return particles_list.size();
  }
  
  /**
   * M�thode pour ajouter une particule au syst�me. Cette particule aura ajout�e � la fin de la liste des particule du syst�me (index maximal).
   * 
   * @param p La particule ajout�e au syst�me.
   */
  public void add(SParticle p)
  {
    particles_list.add(p);
  }
  
  /**
   * M�thode pour retirer la derni�re particule inser�e dans le syst�me.
   * 
   * @return La derni�re particule inser�e dans le syst�me et qui fut retir�e.
   * @throws UnsupportedOperationException Si le syst�me ne poss�de pas de particule.
   */
  public SParticle removeLast() throws UnsupportedOperationException
  {
    // V�rifier que la liste n'est pas vide.
    if(particles_list.size() == 0)
      throw new UnsupportedOperationException("Erreur SParticlesSystem 003 : La liste de particule est vide.");
      
    return particles_list.remove(particles_list.size()-1);
  }
  
  /**
   * M�thode pour obtenir la force �lectrique appliqu�e sur une particule par les autres charges du syst�me.
   * 
   * @param index L'indice de la particule qui va subir la force �lectrique.
   * @return La force �lectrique appliqu�e sur la particule.
   * @throws IndexOutOfBoundsException Si l'indice ne concorde pas avec une particule du syst�me.
   */
  public SVector3d evaluateForce(int index) throws IndexOutOfBoundsException
  {
    throw new SNoImplementationException("La m�thode n'a pas �t� impl�ment�e.");
    
  }
    
  /**
   * M�thode pour construire un syst�me de particule � partir d'une liste de positionnment des particules composant le syst�me.
   * 
   * @param Q La charge totale.
   * @param list La liste des particules.
   * @return Le syst�me de particules.
   */
  public static SParticlesSystem buildSystem(double Q, List<SVector3d> list)
  {
    // Allocation de la m�moire au syst�me.
    SParticlesSystem system = new SParticlesSystem();
    
    // D�terminer la charge de chaque particule.
    double Q_particle = Q / (double)list.size();
    
    // Construire les particules.
    for(SVector3d v : list)
      system.add(new SParticle(Q_particle, v));
    
    return system;
  }
  
  /**
   * M�thode pour construire un syst�me de particules situ� le long d'une ligne align�e sur l'axe x positif.
   * 
   * @param Q La charge totale.
   * @param size La taille de la ligne.
   * @param N Le nombre de particules le long de la ligne (la discr�tisation).
   * @return Le syst�me de particles.
   * @throws SRuntimeException S'il y a eu une erreur dans les param�tres.
   */
  public static SParticlesSystem buildLineX(double Q, double size, int N) throws SRuntimeException
  {
    return buildSystem(Q, SGeometricDiscretization.positiveLineXDiscretization(size, N));
  }
  
  /**
   * M�thode pour construire un syst�me de particules situ� sur un carr� situ� dans le plan XY positif.
   * 
   * @param Q La charge totale.
   * @param size La taille des c�t�s du carr�.
   * @param N Le nombre de particules sur le carr� dans le plan XY (la discr�tisation).
   * @return Le syst�me de particles.
   * @throws SRuntimeException S'il y a eu une erreur dans les param�tres.
   */
  public static SParticlesSystem buildSquareXY(double Q, double size, int N) throws SRuntimeException
  {
    return buildSystem(Q, SGeometricDiscretization.positiveSquareXYDiscretization(size, (int)Math.sqrt(N)));
  }
  
  @Override
  public void write(BufferedWriter bw) throws IOException 
  {
    bw.write(SKeyWordDecoder.KW_PARTICLES_SYSTEM);
    bw.write(SStringUtil.END_LINE_CARACTER);
    
    //�crire les propri�t�s de la classe SSphereGeometry et ses param�tres h�rit�s
    writeSParticlesSystemParameter(bw);
    
    bw.write(SKeyWordDecoder.KW_END);
    bw.write(SStringUtil.END_LINE_CARACTER);
    bw.write(SStringUtil.END_LINE_CARACTER);
  }
  
  /**
   * M�thode pour �crire les param�tres associ�s � la classe SParticlesSystem et ses param�tres h�rit�s.
   * 
   * @param bw Le BufferedWriter �crivant l'information dans un fichier txt.
   * @throws IOException Si une erreur I/O s'est produite.
   * @see IOException
   */
  protected void writeSParticlesSystemParameter(BufferedWriter bw) throws IOException
  {
    // Faire l'�criture de toutes les particules.
    for(SParticle p : particles_list)
      p.write(bw);
  }
  
  @Override
  public String getReadableName() 
  {
    return SKeyWordDecoder.KW_PARTICLES_SYSTEM;
  }

  @Override
  public String[] getReadableParameterName()
  {
    String[] other_parameters = super.getReadableParameterName();
    
    return SStringUtil.merge(other_parameters, KEYWORD_PARAMETER);
  }
  
  @Override
  protected void readingInitialization() throws SInitializationException 
  {
   
  }

  @Override
  protected boolean read(SBufferedReader sbr, int code, String remaining_line) throws SReadingException, IOException
  {
    switch(code)
    {
      case SKeyWordDecoder.CODE_PARTICLE : particles_list.add(new SParticle(sbr)); return true;
      
      default : return false;
    }
  }

  @Override
  public String toString() 
  {
    StringBuffer bString = new StringBuffer();
    
    for(int i = 0; i < particles_list.size(); i++)
    {
      bString.append((i+1) + "- ").append(particles_list.get(i).toString()).append("\n");
    }
    
    return bString.toString();
  }

}// fin de la classe SParticlesSystem
