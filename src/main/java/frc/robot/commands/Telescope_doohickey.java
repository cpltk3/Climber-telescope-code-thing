// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class Telescope_doohickey extends Command {
  private Telescope_doohickey m_Subsystem = new Telescope_doohickey();
    private double m_Speed;
    /** Creates a new Telescope_doohickey. */
    public Telescope_doohickey(Telescope_doohickey Subsystem, double speed) {
    m_Subsystem = Subsystem;
    m_Speed = speed;
    addRequirements(m_Subsystem);
    
        // Use addRequirements() here to declare subsystem dependencies.
      }
    
      public Telescope_doohickey() {
      //TODOhhh Auto-generated constructor stub
    }
  
      private void addRequirements(Telescope_doohickey m_Subsystem2) {
      // e e e
      throw new UnsupportedOperationException("Unimplemented method 'addRequirements'");
    }
  
    // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    m_Subsystem.setTelescope(m_Speed);

  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    m_Subsystem.setTelescope(0);
      }
    
      private void setTelescope(double m_Speed) {
        
        throw new UnsupportedOperationException("Unimplemented method 'setTelescope'");
      }
    
      // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
