package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeArm extends SubsystemBase {

    private double stowed = 0;
    private double extended = 90;
    private double MoOutMan = 0.25;
    private int angtolL = 2;
    private int angtolS = -2;
    private TalonFX motor;

    public IntakeArm() {   
        motor = new TalonFX(1);
    }

    @Override
    public void periodic() {

    }

    public double readAngle() {
        return motor.getPosition().getValueAsDouble() * 360;
    }

    public void moveyoahh() {
        boolean checked = false;
        while (checked != true) {
            if (readAngle() > extended) {
                motor.set(-0.5);
            } else if (readAngle() < extended) {
                motor.set(0.5);
            }
            checked = reached();
        }
    }

    public boolean reached() {
        
        if (readAngle() >= extended + angtolS && readAngle() <= extended + angtolL) {
            return true;
        } else {
            return false; 
        }
    }

    
} 