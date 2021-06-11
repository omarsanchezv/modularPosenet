package cucei.modular.poseestimation.utilities

import android.graphics.Color

enum class ColorStatus(val color: Int){
    DISABLED(Color.TRANSPARENT),
    DANGER(Color.RED),
    SECURE(Color.GREEN)
}
