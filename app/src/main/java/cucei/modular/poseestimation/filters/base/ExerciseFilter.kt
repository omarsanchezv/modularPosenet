package cucei.modular.poseestimation.filters.base

import cucei.modular.poseestimation.utilities.ColorStatus
import org.tensorflow.lite.examples.posenet.lib.BodyPart
import org.tensorflow.lite.examples.posenet.lib.Person

interface ExerciseFilter {
    fun setFilter(person: Person)
    fun getBodyJoints(): List<Triple<BodyPart, BodyPart, ColorStatus>>
}