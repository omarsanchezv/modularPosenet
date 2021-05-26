package cucei.modular.poseestimation.utilities

interface CameraType {
    val camera: Int
    val rotation: Float
}

class FrontCamera :CameraType{
    override val camera: Int
        get() = 0
    override val rotation: Float
        get() = 90.0f
}

class SelfieCamera :CameraType{
    override val camera: Int
        get() = 1
    override val rotation: Float
        get() = 270.0f
}
