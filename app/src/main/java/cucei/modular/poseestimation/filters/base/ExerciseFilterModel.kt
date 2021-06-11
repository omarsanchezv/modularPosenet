package cucei.modular.poseestimation.filters.base

import org.tensorflow.lite.examples.posenet.lib.BodyPart
import org.tensorflow.lite.examples.posenet.lib.Position

interface ExerciseFilterModel {
    fun isSafe(): Boolean
    fun setPosition(bodyPart: BodyPart, position: Position)

}