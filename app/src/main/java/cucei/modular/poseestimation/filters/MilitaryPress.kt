package cucei.modular.poseestimation.filters

import cucei.modular.poseestimation.filters.base.ExerciseFilter
import cucei.modular.poseestimation.utilities.ColorStatus
import org.tensorflow.lite.examples.posenet.lib.BodyPart
import org.tensorflow.lite.examples.posenet.lib.Person
import java.util.*

class MilitaryPress : ExerciseFilter {

    private var blockBodyJoints = defaultValue()

    override fun getBodyJoints(): List<Triple<BodyPart, BodyPart, ColorStatus>> = blockBodyJoints

    override fun setFilter(person: Person) {
        MilitaryPressModel().apply {
            person.keyPoints.forEach { keyPoint ->
                this.setPosition(keyPoint.bodyPart, keyPoint.position)
            }
            if (this.isSafe()) {
                applyRule(this)
            } else {
                disableLines()
            }
        }
    }

    private fun disableLines() {
        blockBodyJoints = defaultValue()
    }

    private fun applyRule(model: MilitaryPressModel) {
        val lines = ArrayList<Triple<BodyPart, BodyPart, ColorStatus>>()
        lines.add(addLeftForearm(model))
        lines.add(addLeftBicep(model))
        lines.add(addRightForearm(model))
        lines.add(addRightBicep(model))
        blockBodyJoints = lines.toList()
    }

    private fun addLeftForearm(model: MilitaryPressModel): Triple<BodyPart, BodyPart, ColorStatus> {
        return Triple(
            BodyPart.LEFT_WRIST, BodyPart.LEFT_ELBOW,
            if (model.leftElbowAngle() > 65) {
                ColorStatus.SECURE
            } else {
                ColorStatus.DANGER
            }
        )
    }

    private fun addLeftBicep(model: MilitaryPressModel): Triple<BodyPart, BodyPart, ColorStatus> {
        return Triple(
            BodyPart.LEFT_ELBOW, BodyPart.LEFT_SHOULDER,
            if (model.leftShoulderAngle() > 80) {
                ColorStatus.SECURE
            } else {
                ColorStatus.DANGER
            }
        )
    }

    private fun addRightForearm(model: MilitaryPressModel): Triple<BodyPart, BodyPart, ColorStatus> {
        return Triple(
            BodyPart.RIGHT_ELBOW, BodyPart.RIGHT_WRIST,
            if (model.rightElbowAngle() > 65) {
                ColorStatus.SECURE
            } else {
                ColorStatus.DANGER
            }
        )
    }

    private fun addRightBicep(model: MilitaryPressModel): Triple<BodyPart, BodyPart, ColorStatus> {
        return Triple(
            BodyPart.RIGHT_SHOULDER, BodyPart.RIGHT_ELBOW,
            if (model.rightShoulderAngle() > 80) {
                ColorStatus.SECURE
            } else {
                ColorStatus.DANGER
            }
        )
    }

    private fun defaultValue() = mutableListOf(
        Triple(BodyPart.LEFT_WRIST, BodyPart.LEFT_ELBOW, ColorStatus.DISABLED),
        Triple(BodyPart.LEFT_ELBOW, BodyPart.LEFT_SHOULDER, ColorStatus.DISABLED),
        Triple(BodyPart.RIGHT_SHOULDER, BodyPart.RIGHT_ELBOW, ColorStatus.DISABLED),
        Triple(BodyPart.RIGHT_ELBOW, BodyPart.RIGHT_WRIST, ColorStatus.DISABLED)
    ).toList()
}
