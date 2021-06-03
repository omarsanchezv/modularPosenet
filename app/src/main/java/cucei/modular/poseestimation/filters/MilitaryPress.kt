package cucei.modular.poseestimation.filters

import android.graphics.Color
import org.tensorflow.lite.examples.posenet.lib.BodyPart
import org.tensorflow.lite.examples.posenet.lib.Person
import kotlin.math.abs
import kotlin.math.atan


class MilitaryPress : ExerciseFilter {
    private val blockBodyJoints = listOf(
        Triple(BodyPart.LEFT_WRIST, BodyPart.LEFT_ELBOW, Color.RED),
        Triple(BodyPart.LEFT_ELBOW, BodyPart.LEFT_SHOULDER, Color.RED),
        Triple(BodyPart.LEFT_SHOULDER, BodyPart.RIGHT_SHOULDER, Color.RED),
        Triple(BodyPart.RIGHT_SHOULDER, BodyPart.RIGHT_ELBOW, Color.RED),
        Triple(BodyPart.RIGHT_ELBOW, BodyPart.RIGHT_WRIST,Color.RED),
        Triple(BodyPart.LEFT_SHOULDER, BodyPart.LEFT_HIP,Color.RED),
        Triple(BodyPart.RIGHT_HIP, BodyPart.RIGHT_SHOULDER,Color.RED)
    )
    override fun getBodyJoints(): List<Triple<BodyPart, BodyPart, Int>> {
        return blockBodyJoints
    }

    override fun setFilter(person: Person) {
        val hashMap :LinkedHashMap<BodyPart, List<Int>>  = LinkedHashMap()
        person.keyPoints.forEach { keypoint ->
            hashMap[keypoint.bodyPart] = listOf(keypoint.position.x, keypoint.position.y)
        }

        val leftElbowAngle:Float = getAngles(punto1 = hashMap[BodyPart.LEFT_ELBOW],
            punto2 = hashMap[BodyPart.LEFT_WRIST], punto3 = hashMap[BodyPart.LEFT_SHOULDER])
                println("Ángulo codo izquierdo:$leftElbowAngle")
        println(hashMap)

        val leftShoulderAngle:Float = getAngles(punto1 = hashMap[BodyPart.LEFT_SHOULDER],
        punto2 = hashMap[BodyPart.LEFT_ELBOW], punto3 = hashMap[BodyPart.LEFT_HIP])
            println("Ángulo hombro izquierdo:$leftShoulderAngle")
    }

    private fun getAngles(punto1:List<Int>?, punto2:List<Int>?, punto3:List<Int>?): Float{
        if(punto1 != null && punto2 != null && punto3 != null) {
            var distancia1: Float = getDistance(punto1, punto2)
            var distancia2: Float = getDistance(punto3, punto1)
            var angle: Float = atan((distancia1 - distancia2) / 1 + (distancia1 * distancia2))
            return angle
        }
        return 0.0f
    }
    private fun getDistance(punto1:List<Int>, punto2:List<Int>): Float{
        val incrementox:Int = punto2[0] - punto1[0]
        val incrementoy:Int = punto2[1] - punto1[1]
        if (incrementoy != 0) {
            return (abs(incrementox) / abs(incrementoy)).toFloat()
        }
        return 0.0f
    }
}
