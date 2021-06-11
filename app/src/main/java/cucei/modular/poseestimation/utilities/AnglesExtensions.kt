package cucei.modular.poseestimation.utilities

import org.tensorflow.lite.examples.posenet.lib.Position
import kotlin.math.PI
import kotlin.math.atan
import kotlin.math.round

class AnglesExtensions {
    companion object{
        fun getAngles(punto1: Position, punto2: Position, punto3: Position): Double {
            val distancia1: Double = getDistance(punto1, punto2)
            val distancia2: Double = getDistance(punto1, punto3)
            val angle: Double = atan((distancia2 - distancia1) / 1 + (distancia2 * distancia1))
            var angleDegree: Double = (angle * 180) / PI
            if (angleDegree <= 0) {
                angleDegree += 180
            }
            return round(angleDegree)
        }
        private fun getDistance(punto1: Position, punto2: Position): Double {
            val incrementox: Int = punto2.x - punto1.x
            val incrementoy: Int = punto2.y - punto1.y
            return if (incrementoy != 0) {
                (incrementox) / (incrementoy).toDouble()
            } else {
                0.00
            }
        }
    }
}