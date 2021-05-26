package cucei.modular.poseestimation.filters

import org.tensorflow.lite.examples.posenet.lib.BodyPart
import org.tensorflow.lite.examples.posenet.lib.Person

interface ExerciseFilter {
    fun setFilter(person: Person)
    fun getBodyJoints(): List<Triple<BodyPart,BodyPart,Int>>
}