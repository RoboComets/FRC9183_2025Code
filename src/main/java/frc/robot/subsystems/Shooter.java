// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import java.util.Timer;

import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
//import com.revrobotics.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkMax;
//!!!!!!!!!!!!!!!
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine.Config;
//!!!!!!!!!!!!!!!


// import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
// import edu.wpi.first.wpilibj2.command.button.JoystickButton;
// import edu.wpi.first.wpilibj.XboxController;

public class Shooter extends SubsystemBase {
  SparkMax shoot = new SparkMax(37, SparkMax.MotorType.kBrushed);
  //CANSparkMax algaeShoot = new CANSparkMax(39,MotorType.kBrushed);
  //CANSparkMax algaeArm = new CANSparkMax(38,MotorType.kBrushed);
    public boolean increaseTimer;
    /** Creates a new Shooter. */
    public Shooter() {
      SparkMaxConfig shootConfig = new SparkMaxConfig();
     
      shootConfig
        .idleMode(IdleMode.kCoast)
        .inverted(true);
        
        shoot.configure(shootConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
    
    }
   //Shoot the PVC (Coral)
  
    public void shoot() {
      shoot.set(-.5);
    }
    public void stopMotors() {
      shoot.set(0);
    } 
   
    //algae spinning thing
  
    public void dropAlgae() {
      //algaeShoot.set(.25);
    }
    public void holdAlgae() {
      //algaeShoot.set(-0.35);
    }
    public void lowerAlgaeArm() {
      //algaeArm.set(-.33);
      
    }
    public void riseAlgaeArm() {
     //algaeArm.set(.33);
        
    }
    public void stopAlgaeArm() {
      //algaeArm.set(0);
    }
    public void increaseTimer() {
      increaseTimer = true;
    }
    public void stopTimer() {
      increaseTimer = false;
    }







   @Override
  public void periodic() {
    if (increaseTimer) {
      
    }
  }
  public void stopAlgaeMotor() {
    //algaeShoot.set(0);
    //algaeArm.set(0);
  }
}

