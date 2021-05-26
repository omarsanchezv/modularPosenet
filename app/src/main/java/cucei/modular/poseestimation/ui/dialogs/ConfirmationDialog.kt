package cucei.modular.poseestimation.ui.dialogs

import android.Manifest
import android.app.Dialog
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import cucei.modular.poseestimation.utilities.REQUEST_CAMERA_PERMISSION

class ConfirmationDialog : DialogFragment() {
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog =
        AlertDialog.Builder(requireContext())
            .setMessage("dale permiso a la camara")
            .setPositiveButton(android.R.string.ok) { _, _ ->
                requireParentFragment().requestPermissions(
                    arrayOf(Manifest.permission.CAMERA),
                    REQUEST_CAMERA_PERMISSION
                )
            }
            .setNegativeButton(android.R.string.cancel) { _, _ ->
                requireParentFragment().activity?.finish()
            }
            .create()

}