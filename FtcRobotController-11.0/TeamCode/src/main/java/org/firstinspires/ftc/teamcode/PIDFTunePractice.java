package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@TeleOp
public class PIDFTunePractice extends OpMode {
    public DcMotorEx FlywheelMotor;

    public double highvelocity = 1500;
    public double  lowvelocity = 900;

    double currentTargetVelo = highvelocity;

    double F = 0;
    double P = 0;

    double[] stepSizes = {10.0, 1.0, 0.1, 0.001, 0.0001};

    int stepIndex = 1;

    @Override
    public void init() {
        FlywheelMotor = hardwareMap.get(DcMotorEx.class, "flywheel");
        FlywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        FlywheelMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        FlywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,pidfCoefficients);
        telemetry.addLine("Init complete");

    }

    @Override
    public void loop() {
        //get all our gamepad commands
        //set target velocity
        //update telemetry

        if (gamepad1.yWasPressed()) {
            if (currentTargetVelo == highvelocity) {
                currentTargetVelo = lowvelocity;
            } else {
                currentTargetVelo = highvelocity;
            }

        }

        if(gamepad1.bWasPressed()) {
            stepIndex = (stepIndex + 1) % stepSizes.length;
        }

        if(gamepad1.dpadLeftWasPressed()) {
            F -= stepSizes[stepIndex];
        }

        if (gamepad1.dpadRightWasPressed()) {
            F += stepSizes[stepIndex];
        }

        if (gamepad1.dpadUpWasPressed()) {
            P += stepSizes[stepIndex];
        }

        if(gamepad1.dpadDownWasPressed()) {
            P-= stepSizes[stepIndex];
        }

        // set new PIDF coefficients
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P,0,0,F);
        FlywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,pidfCoefficients);

        // set new velo
        FlywheelMotor.setVelocity(currentTargetVelo);

        double currentVelo = FlywheelMotor.getVelocity();
        double error = currentTargetVelo - currentVelo;

        telemetry.addData("Target Velo", currentTargetVelo);
        telemetry.addData("Current Velo","%,2f",currentVelo);
        telemetry.addData("Error","%,2f",error);
        telemetry.addLine("--------------------");
        telemetry.addData("Tuning P", "%.4f (D-pad U/D",P);
        telemetry.addData("Tuning F", "%.4f (D-pad L/R",F);
        telemetry.addData("Step size","%.4f (B button)",stepSizes[stepIndex]);

    }
}
