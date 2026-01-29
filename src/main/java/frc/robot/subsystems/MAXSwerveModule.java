// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;
/*
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkRelativeEncoder;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkAbsoluteEncoder;
import com.revrobotics.spark.SparkClosedLoopController;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.ClosedLoopConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;
import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.RelativeEncoder;

import frc.robot.Constants.ModuleConstants;

// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import com.revrobotics.spark.SparkClosedLoopController;

import com.revrobotics.spark.SparkRelativeEncoder;

import frc.robot.Constants.ModuleConstants;

// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.



import com.revrobotics.spark.SparkMax;/* 
import com.revrobotics.spark.EncoderType;
import com.revrobotics.spark.AbsoluteEncoderType;
import com.revrobotics.spark.SparkMaxConfig;
import com.revrobotics.spark.SparkAnalogEncoder;
import com.revrobotics.spark.SparkMax.MotorType;
import com.revrobotics.spark.SparkMax.RelativeEncoder;
import com.revrobotics.spark.SparkMax.AbsoluteEncoder;
import com.revrobotics.SparkMax;
import com.revrobotics.SparkMax.MotorType;
import com.revrobotics.SparkMax.RelativeEncoder;
import com.revrobotics.SparkMax.AbsoluteEncoder;
import com.revrobotics.SparkPIDController; // Might still be used depending on your implementation
import com.revrobotics.SparkAnalogSensor;*
import com.revrobotics.spark.SparkClosedLoopController;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import frc.robot.Constants.ModuleConstants;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkLowLevel.MotorType;

// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBase.ResetMode;
import com.revrobotics.spark.config.SparkBase.PersistMode;
import com.revrobotics.spark.Encoder;
import com.revrobotics.spark.AbsoluteEncoder;
// Note: These encoder classes reflect REVLib 2025’s new API.


import frc.robot.Constants.ModuleConstants;


import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.SparkMax.IdleMode;
import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.SparkClosedLoopController;
import com.revrobotics.SparkMaxConfig;
import com.revrobotics.SparkAbsoluteEncoder.Type;

import frc.robot.Constants.ModuleConstants;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;

import com.revrobotics.SparkMax;
import com.revrobotics.SparkMaxPIDController;
import com.revrobotics.SparkMaxAbsoluteEncoder;
import com.revrobotics.SparkMaxRelativeEncoder;
import com.revrobotics.SparkMax.ControlType;
import com.revrobotics.SparkMax.AbsoluteEncoderType;
import com.revrobotics.SparkMax.IdleMode;
import com.revrobotics.SparkMaxConfig;

import frc.robot.Constants.ModuleConstants;


import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;

import com.revrobotics.CANSparkMax;
import com.revrobotics.SparkPIDController;
import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.CANSparkMax.ControlType;
import com.revrobotics.CANSparkMax.IdleMode;
import com.revrobotics.CANSparkMax.SoftLimitDirection;
import com.revrobotics.CANSparkBase.FaultID;
import com.revrobotics.CANSparkBase.SmartCurrentLimitConfig;
import com.revrobotics.CANSparkBase.EncoderType;

import frc.robot.Constants.ModuleConstants;
*/

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.controller.ProfiledPIDController;

// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.math.trajectory.TrapezoidProfile.Constraints;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.RelativeEncoder;
//import com.revrobotics.spark.SparkMax.ControlType;
//import com.revrobotics.SparkMax.IdleMode;
//import com.revrobotics.spark.SparkBase.EncoderType;
//import com.revrobotics.SparkBase.SmartCurrentLimitConfig;
import com.revrobotics.config.BaseConfig;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.thethriftybot.ThriftyNova.PIDConfig;

import frc.robot.Constants.ModuleConstants;

//!!!!!!!!!!!!!!!
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine.Config;

//!!!!!!!!!!!!!!!
public class MAXSwerveModule {
  private final SparkMax m_drivingSparkMax;
  private final SparkMax m_turningSparkMax;

  private final RelativeEncoder m_drivingEncoder;
  private final AbsoluteEncoder m_turningEncoder;

  private final SparkClosedLoopController m_drivingClosedLoopController;
  private final SparkClosedLoopController m_turningClosedLoopController;

  private final ProfiledPIDController m_drivingController;
  private final ProfiledPIDController m_turningController;

  private double m_chassisAngularOffset = 0;
  private SwerveModuleState m_desiredState = new SwerveModuleState(0.0, new Rotation2d());

  public MAXSwerveModule(int drivingCANId, int turningCANId, double chassisAngularOffset) {
    m_drivingSparkMax = new SparkMax(drivingCANId, SparkMax.MotorType.kBrushless);
    m_turningSparkMax = new SparkMax(turningCANId, SparkMax.MotorType.kBrushless);

    SparkMaxConfig driveConfig = new SparkMaxConfig();
    SparkMaxConfig turnConfig = new SparkMaxConfig();
    driveConfig.closedLoop
    .feedbackSensor(FeedbackSensor.kPrimaryEncoder);
    turnConfig.closedLoop
    .feedbackSensor(FeedbackSensor.kAbsoluteEncoder);
    turnConfig.absoluteEncoder.inverted(false);
    driveConfig.smartCurrentLimit(ModuleConstants.kDrivingMotorCurrentLimit);
    turnConfig.smartCurrentLimit(ModuleConstants.kTurningMotorCurrentLimit);
    turnConfig.inverted(true);
    driveConfig.idleMode(ModuleConstants.kDrivingMotorIdleMode);
    turnConfig.idleMode(ModuleConstants.kTurningMotorIdleMode);

    m_drivingSparkMax.configure(driveConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
    m_turningSparkMax.configure(turnConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);

    m_drivingEncoder = m_drivingSparkMax.getEncoder();
    m_turningEncoder = m_turningSparkMax.getAbsoluteEncoder();

    m_drivingClosedLoopController = m_drivingSparkMax.getClosedLoopController();
    m_turningClosedLoopController = m_turningSparkMax.getClosedLoopController();


    // m_drivingClosedLoopController.setFeedbackDevice(m_drivingEncoder);
    // m_turningClosedLoopController.

    // m_drivingEncoder. positionConversionFactor(ModuleConstants.kDrivingEncoderPositionFactor);
    // m_drivingEncoder.setVelocityConversionFactor(ModuleConstants.kDrivingEncoderVelocityFactor);
    // m_turningEncoder.setPositionConversionFactor(ModuleConstants.kTurningEncoderPositionFactor);
    // m_turningEncoder.setVelocityConversionFactor(ModuleConstants.kTurningEncoderVelocityFactor);


    // m_turningClosedLoopController.setPositionClosedLoopWrappingEnabled(true);
    // m_turningClosedLoopController
    //     .setPositionClosedLoopWrappingMinInput(ModuleConstants.kTurningEncoderPositionClosedLoopMinInput);
    // m_turningClosedLoopController
    //     .setPositionClosedLoopWrappingMaxInput(ModuleConstants.kTurningEncoderPositionClosedLoopMaxInput);
    m_drivingController = new ProfiledPIDController(ModuleConstants.kDrivingP, ModuleConstants.kDrivingI, ModuleConstants.kDrivingD, new Constraints(1, 5));
    m_turningController = new ProfiledPIDController(ModuleConstants.kDrivingP, ModuleConstants.kDrivingI, ModuleConstants.kDrivingD, new Constraints(1, 5));
    // m_turningClosedLoopController.setP(ModuleConstants.kTurningP);
    // m_turningClosedLoopController.setI(ModuleConstants.kTurningI);
    // m_turningClosedLoopController.setD(ModuleConstants.kTurningD);
    // m_turningClosedLoopController.setFF(ModuleConstants.kTurningFF);
    // m_turningClosedLoopController.setOutputRange(ModuleConstants.kTurningMinOutput, ModuleConstants.kTurningMaxOutput);

    m_chassisAngularOffset = chassisAngularOffset;
    m_desiredState.angle = new Rotation2d(m_turningEncoder.getPosition());
    m_drivingEncoder.setPosition(0);
  }

  public SwerveModuleState getState() {
    return new SwerveModuleState(m_drivingEncoder.getVelocity(),
        new Rotation2d(m_turningEncoder.getPosition() - m_chassisAngularOffset));
  }

  public SwerveModulePosition getPosition() {
    return new SwerveModulePosition(
        m_drivingEncoder.getPosition(),
        new Rotation2d(m_turningEncoder.getPosition() - m_chassisAngularOffset));
  }

  public void setDesiredState(SwerveModuleState desiredState) {
    SwerveModuleState correctedDesiredState = new SwerveModuleState(
        desiredState.speedMetersPerSecond,
        desiredState.angle.plus(Rotation2d.fromRadians(m_chassisAngularOffset)));

    SwerveModuleState optimizedDesiredState = SwerveModuleState.optimize(correctedDesiredState,
        new Rotation2d(m_turningEncoder.getPosition()));

    m_drivingClosedLoopController.setReference(optimizedDesiredState.speedMetersPerSecond, ControlType.kVelocity);
    m_turningClosedLoopController.setReference(optimizedDesiredState.angle.getRadians(), ControlType.kPosition);

    m_desiredState = desiredState;
  }

  public void resetEncoders() {
    m_drivingEncoder.setPosition(0);
  }
}

/*
 * 
 * 
 * 
 * 
 * 
 * //import com.revrobotics.AbsoluteEncoder.Type;
 * 
 * //import com.revrobotics.ClosedLoopController;
 * 
 * 
 * public class MAXSwerveModule {
 * private final SparkMax m_drivingSparkMax;
 * 
 * private final SparkMax m_turningSparkMax;
 * 
 * private final RelativeEncoder m_drivingEncoder;
 * private final AbsoluteEncoder m_turningEncoder;
 * 
 * private final SparkClosedLoopController m_drivingPIDController;
 * private final SparkClosedLoopController m_turningPIDController;
 * 
 * private double m_chassisAngularOffset = 0;
 * private SwerveModuleState m_desiredState = new SwerveModuleState(0.0, new
 * Rotation2d());
 * 
 * /**
 * Constructs a MAXSwerveModule and configures the driving and turning motor,
 * encoder, and PID controller. This configuration is specific to the REV
 * MAXSwerve Module built with NEOs, SPARKS MAX, and a Through Bore
 * Encoder.
 *
 * public MAXSwerveModule(int drivingCANId, int turningCANId, double
 * chassisAngularOffset) {
 * m_drivingSparkMax = new SparkMax(drivingCANId, MotorType.kBrushless);
 * m_turningSparkMax = new SparkMax(turningCANId, MotorType.kBrushless);
 * 
 * // Factory reset, so we get the SPARKS MAX to a known state before
 * configuring
 * // them. This is useful in case a SPARK MAX is swapped out.
 * //m_drivingSparkMax.restoreFactoryDefaults();
 * 
 * 
 * //m_turningSparkMax.restoreFactoryDefaults();
 * 
 * //SparkMaxConfig config = new SparkMaxConfig();
 * //config.encoder
 * // .positionClosedLoopController
 * // .velocityConversionFactor(ModuleConstants.kDrivingEncoderVelocityFactor)
 * // .positionConversionFactor(ModuleConstants.kDrivingEncoderPositionFactor);
 * //.restoreFactoryDefaults(m_drivingSparkMax)
 * //.restoreFactoryDefaults(m_turningSparkMax)
 * //config.closedLoop
 * // .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
 * // .feedbackSensor(FeedbackSensor.kAbsoluteEncoder);
 * // Persist parameters to retain configuration in the event of a power cycle
 * //spark.configure(config, ResetMode.kResetSafeParameters,
 * PersistMode.kPersistParameters);
 * 
 * 
 * // Setup encoders and PID controllers for the driving and turning SPARKS MAX.
 * m_drivingEncoder = m_drivingSparkMax.getEncoder();
 * m_turningEncoder = m_turningSparkMax.getAbsoluteEncoder(Type.kDutyCycle);
 * m_drivingPIDController = m_drivingSparkMax.getClosedLoopController();
 * m_turningPIDController = m_turningSparkMax.getClosedLoopController();
 * //m_drivingPIDController.setFeedbackDevice(m_drivingEncoder);
 * 
 * 
 * 
 * //m_turningPIDController.setFeedbackDevice(m_turningEncoder);
 * 
 * // Apply position and velocity conversion factors for the driving encoder.
 * The
 * // native units for position and velocity are rotations and RPM,
 * respectively,
 * // but we want meters and meters per second to use with WPILib's swerve APIs.
 * //m_drivingEncoder.setPositionConversionFactor(ModuleConstants.
 * kDrivingEncoderPositionFactor);
 * //m_drivingEncoder.setVelocityConversionFactor(ModuleConstants.
 * kDrivingEncoderVelocityFactor);
 * 
 * // Apply position and velocity conversion factors for the turning encoder. We
 * // want these in radians and radians per second to use with WPILib's swerve
 * // APIs.
 * //m_turningEncoder.setPositionConversionFactor(ModuleConstants.
 * kTurningEncoderPositionFactor);
 * //m_turningEncoder.setVelocityConversionFactor(ModuleConstants.
 * kTurningEncoderVelocityFactor);
 * 
 * // Invert the turning encoder, since the output shaft rotates in the opposite
 * direction of
 * // the steering motor in the MAXSwerve Module.
 * //m_turningEncoder.setInverted(ModuleConstants.kTurningEncoderInverted);
 * 
 * // Enable PID wrap around for the turning motor. This will allow the PID
 * // controller to go through 0 to get to the setpoint i.e. going from 350
 * degrees
 * // to 10 degrees will go through 0 rather than the other direction which is a
 * // longer route.
 * m_turningPIDController.setPositionPIDWrappingEnabled(true);
 * m_turningPIDController.setPositionPIDWrappingMinInput(ModuleConstants.
 * kTurningEncoderPositionPIDMinInput);
 * m_turningPIDController.setPositionPIDWrappingMaxInput(ModuleConstants.
 * kTurningEncoderPositionPIDMaxInput);
 * 
 * // Set the PID gains for the driving motor. Note these are example gains, and
 * you
 * // may need to tune them for your own robot!
 * m_drivingPIDController.setP(ModuleConstants.kDrivingP);
 * m_drivingPIDController.setI(ModuleConstants.kDrivingI);
 * m_drivingPIDController.setD(ModuleConstants.kDrivingD);
 * m_drivingPIDController.setFF(ModuleConstants.kDrivingFF);
 * m_drivingPIDController.setOutputRange(ModuleConstants.kDrivingMinOutput,
 * ModuleConstants.kDrivingMaxOutput);
 * 
 * // Set the PID gains for the turning motor. Note these are example gains, and
 * you
 * // may need to tune them for your own robot!
 * m_turningPIDController.setP(ModuleConstants.kTurningP);
 * m_turningPIDController.setI(ModuleConstants.kTurningI);
 * m_turningPIDController.setD(ModuleConstants.kTurningD);
 * m_turningPIDController.setFF(ModuleConstants.kTurningFF);
 * m_turningPIDController.setOutputRange(ModuleConstants.kTurningMinOutput,
 * ModuleConstants.kTurningMaxOutput);
 * 
 * m_drivingSparkMax.setIdleMode(ModuleConstants.kDrivingMotorIdleMode);
 * m_turningSparkMax.setIdleMode(ModuleConstants.kTurningMotorIdleMode);
 * m_drivingSparkMax.setSmartCurrentLimit(ModuleConstants.
 * kDrivingMotorCurrentLimit);
 * m_turningSparkMax.setSmartCurrentLimit(ModuleConstants.
 * kTurningMotorCurrentLimit);
 * 
 * // Save the SPARK MAX configurations. If a SPARK MAX browns out during
 * // operation, it will maintain the above configurations.
 * m_drivingSparkMax.burnFlash();
 * m_turningSparkMax.burnFlash();
 * 
 * m_chassisAngularOffset = chassisAngularOffset;
 * m_desiredState.angle = new Rotation2d(m_turningEncoder.getPosition());
 * m_drivingEncoder.setPosition(0);
 * }
 * 
 * /**
 * Returns the current state of the module.
 *
 * @return The current state of the module.
 *
 * public SwerveModuleState getState() {
 * // Apply chassis angular offset to the encoder position to get the position
 * // relative to the chassis.
 * return new SwerveModuleState(m_drivingEncoder.getVelocity(),
 * new Rotation2d(m_turningEncoder.getPosition() - m_chassisAngularOffset));
 * }
 * 
 * /**
 * Returns the current position of the module.
 *
 * @return The current position of the module.
 *
 * public SwerveModulePosition getPosition() {
 * // Apply chassis angular offset to the encoder position to get the position
 * // relative to the chassis.
 * return new SwerveModulePosition(
 * m_drivingEncoder.getPosition(),
 * new Rotation2d(m_turningEncoder.getPosition() - m_chassisAngularOffset));
 * }
 * 
 * /**
 * Sets the desired state for the module.
 *
 * @param desiredState Desired state with speed and angle.
 *
 * public void setDesiredState(SwerveModuleState desiredState) {
 * // Apply chassis angular offset to the desired state.
 * SwerveModuleState correctedDesiredState = new SwerveModuleState();
 * correctedDesiredState.speedMetersPerSecond =
 * desiredState.speedMetersPerSecond;
 * correctedDesiredState.angle =
 * desiredState.angle.plus(Rotation2d.fromRadians(m_chassisAngularOffset));
 * 
 * // Optimize the reference state to avoid spinning further than 90 degrees.
 * SwerveModuleState optimizedDesiredState =
 * SwerveModuleState.optimize(correctedDesiredState,
 * new Rotation2d(m_turningEncoder.getPosition()));
 * 
 * // Command driving and turning SPARKS MAX towards their respective setpoints.
 * m_drivingPIDController.setReference(optimizedDesiredState.
 * speedMetersPerSecond, SparkMax.ControlType.kVelocity);
 * m_turningPIDController.setReference(optimizedDesiredState.angle.getRadians(),
 * SparkMax.ControlType.kPosition);
 * 
 * m_desiredState = desiredState;
 * }
 * 
 * /** Zeroes all the SwerveModule encoders. *
 * public void resetEncoders() {
 * m_drivingEncoder.setPosition(0);
 * }
 * }
 */