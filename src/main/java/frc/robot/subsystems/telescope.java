// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkLowLevel.MotorType;



public class telescope extends SubsystemBase {
  private static final int TELESCOPE_MOTOR_ID = 0;
    /** Creates a new telescope. */
  
    private double telescopeRotatingArmThing;
    //yoooo aight so this is the variable
  
    public telescope() {
      telescopeRotatingArmThing = 1.0; // place holder nombres, amigo
  
      SparkMax telescopeRotationMotor = new SparkMax(TELESCOPE_MOTOR_ID, MotorType.kBrushless){
      SparkMaxConfig config = new SparkMaxConfig();
      config.voltageCompensation(TELESCOPE_MOTOR_ID);
      }
      // e e e e e e e
  }

  public void setTelescopeRotatingArmthing(double newTelescopeRotatingArmthing){
    telescopeRotationMotor.set(newTelescopeRotatingArmthing);
    
  }
  public double getTelescopeRotatingArmthing(){
    return telescopeRotatingArmThing;
  }



  
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
  public Command TelescopeRotate() {
    return Commands.run(() -> setTelescopeRotatingArmthing(0.1));
  }
}
