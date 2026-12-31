package first.robot.mechanisms;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.hardware.bus.CANPort;
import java.util.function.DoubleSupplier;
import org.wpilib.hardware.discrete.DigitalInput;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

public class Arm implements Mechanism {
    private final DigitalInput limit = new DigitalInput(0);

    private final SparkMax motor = new SparkMax(CANPort.CAN_S0, 6, MotorType.kBrushless);

    public Arm(){
        
        setDefaultCommand(move());
    }

    public Command move() {
    return run(coroutine -> {
          while (true) {
            motor.setThrottle(0);
            coroutine.yield();
          }
        })
        .named("move");
  }
    public Command move(DoubleSupplier leftTrigger, DoubleSupplier rightTrigger) {
    return run(coroutine -> {
          while (true) {
            // double throttle = leftTrigger.getAsDouble() - rightTrigger.getAsDouble();
            // if (throttle < 0 && limit.get()){
            //   motor.stopMotor();
            // } else {
            //   motor.setThrottle(throttle);
            // }
            motor.setThrottle(leftTrigger.getAsDouble() - rightTrigger.getAsDouble());
            coroutine.yield();
          }
        })
        .named("move");
  }
  public Command stop() {
    return run(coroutine -> {
          while (true) {
            motor.setThrottle(0.0);
            coroutine.yield();
          }
        })
        .withPriority(10)
        .named("Idle");
  }

   public void periodic(){

   }

   public boolean getLimitSwitch(){
    return !limit.get();
   }

}
