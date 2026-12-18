package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeRollers extends SubsystemBase {

    private TalonFX motor;

    public IntakeRollers() {
        motor = new TalonFX(2);
    }

    @Override
    public void periodic() {

    }

    public void intake() {
        motor.set(0.75);
    }

    public void outtake() {
        motor.set(-0.75);
    }

    public void STOP() {
        motor.set(0)
    }
}