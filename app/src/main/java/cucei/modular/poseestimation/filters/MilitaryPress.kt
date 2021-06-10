package cucei.modular.poseestimation.filters

import android.graphics.Color
import org.tensorflow.lite.examples.posenet.lib.BodyPart
import org.tensorflow.lite.examples.posenet.lib.Person
import kotlin.math.*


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

    private val hashMap :LinkedHashMap<BodyPart, List<Int>>  = LinkedHashMap()
    override fun getBodyJoints(): List<Triple<BodyPart, BodyPart, Int>> {
        return blockBodyJoints
    }

    override fun setFilter(person: Person) {
        hashMap.clear()
        person.keyPoints.forEach { keypoint ->
            hashMap[keypoint.bodyPart] = listOf(keypoint.position.x, keypoint.position.y)
        }
    }

    private fun getAngles(punto1:List<Int>?, punto2:List<Int>?, punto3:List<Int>?): Double {
        if(punto1 != null && punto2 != null && punto3 != null) {
            val distancia1: Double = getDistance(punto1, punto2)
            val distancia2: Double = getDistance(punto1, punto3)
            val angle: Double = atan((distancia2 - distancia1) / 1 + (distancia2 * distancia1))
            var angleDegree: Double = (angle * 180) / PI
            if (angleDegree <= 0){
                angleDegree += 180
            }
            return round(angleDegree)
        }
        return 0.00
    }
    private fun getDistance(punto1:List<Int>, punto2:List<Int>): Double {
        val incrementox:Int = punto2[0] - punto1[0]
        val incrementoy:Int = punto2[1] - punto1[1]
        if (incrementoy != 0) {
            return (incrementox) / (incrementoy).toDouble()

        }
        return 0.00
    }

    fun leftElbowAngle() = abs(getAngles(punto1 = hashMap[BodyPart.LEFT_ELBOW],
        punto2 = hashMap[BodyPart.LEFT_WRIST], punto3 = hashMap[BodyPart.LEFT_SHOULDER]) - 180)

    fun leftShoulderAngle() = abs(getAngles(punto1 = hashMap[BodyPart.LEFT_SHOULDER],
        punto2 = hashMap[BodyPart.LEFT_ELBOW], punto3 = hashMap[BodyPart.LEFT_HIP]) - 180)

    fun rightElbowAngle() = getAngles(punto1 = hashMap[BodyPart.RIGHT_ELBOW],
        punto2 = hashMap[BodyPart.RIGHT_SHOULDER], punto3 = hashMap[BodyPart.RIGHT_WRIST])

    fun rightShoulderAngle() = getAngles(punto1 = hashMap[BodyPart.RIGHT_SHOULDER],
        punto2 = hashMap[BodyPart.RIGHT_ELBOW], punto3 = hashMap[BodyPart.RIGHT_HIP])

}
