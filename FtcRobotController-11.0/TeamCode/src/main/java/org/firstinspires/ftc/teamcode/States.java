package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

@Autonomous
public class States extends OpMode {

    enum State {
        WAIT_FOR_A,

        WAIT_FOR_B,

        WAIT_FOR_X,

        FINISHED;
    }

    State state = State.WAIT_FOR_A;

@Override
        public void init() { //method within opmode
            state = State.WAIT_FOR_A;
    }

    @Override
    public void loop() { //method within opmode
        telemetry.addData("current state", state);
        switch (state) {
            case WAIT_FOR_A:
                telemetry.addLine("Press A to exit current state");
                if (gamepad1.a) {
                    state = State.WAIT_FOR_B;
                }
                break;

            case WAIT_FOR_B:
                telemetry.addLine("Press B to exit current state");
                if (gamepad1.b) {
                    state = State.WAIT_FOR_X;
                }
                break;

            case WAIT_FOR_X:
                telemetry.addLine("Press X to exit current state");
                if (gamepad1.x) {
                    state = State.FINISHED;
                }
                break;

            default:
                telemetry.addLine("All states completed");
        }

}

}
