package cucei.modular.poseestimation.filters

import cucei.modular.poseestimation.filters.base.ExerciseFilterModel
import cucei.modular.poseestimation.utilities.AnglesExtensions.Companion.getAngles
import org.tensorflow.lite.examples.posenet.lib.BodyPart
import org.tensorflow.lite.examples.posenet.lib.Position
import kotlin.math.abs

class MilitaryPressModel() : ExerciseFilterModel {
    lateinit var leftShoulder: Position
    lateinit var leftWrist: Position
    lateinit var leftHip: Position
    lateinit var leftElbow: Position
    lateinit var rightShoulder: Position
    lateinit var rightWrist: Position
    lateinit var rightHip: Position
    lateinit var rightElbow: Position
    fun leftElbowAngle() = getAngles(leftElbow, leftWrist, leftShoulder)
    fun leftShoulderAngle() = abs(getAngles(leftShoulder, leftElbow, leftHip) - 180)
    fun rightElbowAngle() = getAngles(rightElbow, rightShoulder, rightWrist)
    fun rightShoulderAngle() = getAngles(rightShoulder, rightElbow, rightHip)

    override fun setPosition(bodyPart: BodyPart, position: Position) {
        when (bodyPart) {
            BodyPart.LEFT_SHOULDER -> leftShoulder = position
            BodyPart.LEFT_WRIST -> leftWrist = position
            BodyPart.LEFT_HIP -> leftHip = position
            BodyPart.LEFT_ELBOW -> leftElbow = position
            BodyPart.RIGHT_SHOULDER -> rightShoulder = position
            BodyPart.RIGHT_WRIST -> rightWrist = position
            BodyPart.RIGHT_HIP -> rightHip = position
            BodyPart.RIGHT_ELBOW -> rightElbow = position
            else -> Any()
        }
    }

    override fun isSafe(): Boolean = this::leftShoulder.isInitialized &&
            this::leftShoulder.isInitialized &&
            this::leftWrist.isInitialized &&
            this::leftHip.isInitialized &&
            this::leftElbow.isInitialized &&
            this::rightShoulder.isInitialized &&
            this::rightWrist.isInitialized &&
            this::rightHip.isInitialized &&
            this::rightElbow.isInitialized
}
