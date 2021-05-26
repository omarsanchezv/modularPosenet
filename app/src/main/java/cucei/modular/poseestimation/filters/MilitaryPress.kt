package cucei.modular.poseestimation.filters

import android.graphics.Color
import org.tensorflow.lite.examples.posenet.lib.BodyPart
import org.tensorflow.lite.examples.posenet.lib.Person

class MilitaryPress : ExerciseFilter {
    private val blockBodyJoints = listOf(
        Triple(BodyPart.LEFT_WRIST, BodyPart.LEFT_ELBOW, Color.RED),
        Triple(BodyPart.LEFT_ELBOW, BodyPart.LEFT_SHOULDER, Color.BLUE),
        Triple(BodyPart.LEFT_SHOULDER, BodyPart.RIGHT_SHOULDER, Color.RED),
        Triple(BodyPart.RIGHT_SHOULDER, BodyPart.RIGHT_ELBOW, Color.RED),
        Triple(BodyPart.RIGHT_ELBOW, BodyPart.RIGHT_WRIST,Color.CYAN),
        Triple(BodyPart.LEFT_SHOULDER, BodyPart.LEFT_HIP,Color.RED),
        Triple(BodyPart.RIGHT_HIP, BodyPart.RIGHT_SHOULDER,Color.RED)
    )
    override fun getBodyJoints(): List<Triple<BodyPart, BodyPart, Int>> {
        return blockBodyJoints
    }

    override fun setFilter(person: Person) {

    }
}