package cl.unab.evaluacion_modulo5.ui.register

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.text.InputType
import android.text.format.DateFormat
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TimePicker
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import cl.unab.evaluacion_modulo5.R
import cl.unab.evaluacion_modulo5.data.ActivityItem
import cl.unab.evaluacion_modulo5.databinding.FragmentRegisterBinding
import cl.unab.evaluacion_modulo5.util.Permissions
import cl.unab.evaluacion_modulo5.vm.MainViewModel
import com.google.android.material.snackbar.Snackbar
import java.util.Calendar
import android.text.method.KeyListener

class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by activityViewModels()

    private var dateKeyListener: KeyListener? = null
    private var timeKeyListener: KeyListener? = null

    // Launcher del permiso sensible
    private val galleryPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { result ->
            val granted = result.values.all { it }
            val msg = if (granted) "Permiso concedido" else "Permiso denegado"
            Snackbar.make(requireView(), msg, Snackbar.LENGTH_SHORT).show()
        }

    companion object {
        private const val ARG_INITIAL_NAME = "initialName"
        fun newInstance(initialName: String? = null) = RegisterFragment().apply {
            arguments = Bundle().apply { putString(ARG_INITIAL_NAME, initialName) }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val initialName = arguments?.getString(ARG_INITIAL_NAME)
        if (!initialName.isNullOrBlank()) binding.etName.setText(initialName)

        // Abre pickers para fecha y hora
        dateKeyListener = binding.etDate.keyListener
        timeKeyListener = binding.etTime.keyListener
        binding.etDate.inputType = InputType.TYPE_NULL
        binding.etTime.inputType = InputType.TYPE_NULL
        binding.etDate.keyListener = null
        binding.etTime.keyListener = null

        binding.etDate.setOnClickListener { openDatePicker() }
        binding.etTime.setOnClickListener { openTimePicker() }
        binding.etDate.setOnFocusChangeListener { _, hasFocus -> if (hasFocus) openDatePicker() }
        binding.etTime.setOnFocusChangeListener { _, hasFocus -> if (hasFocus) openTimePicker() }

        // Guardar
        binding.btnSave.setOnClickListener {
            val name = binding.etName.text?.toString().orEmpty().trim()
            val date = binding.etDate.text?.toString().orEmpty().trim() // DD/MM/YYYY
            val time = binding.etTime.text?.toString().orEmpty().trim() // HH:mm
            val desc = binding.etDesc.text?.toString().orEmpty().trim()

            if (name.isEmpty() || date.isEmpty() || time.isEmpty()) {
                Snackbar.make(binding.root, "Completa nombre, fecha y hora", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.addActivity(ActivityItem(name, date, time, desc))
            Snackbar.make(binding.root, "Actividad guardada", Snackbar.LENGTH_SHORT).show()

            binding.etName.text?.clear()
            binding.etDate.text?.clear()
            binding.etTime.text?.clear()
            binding.etDesc.text?.clear()

        }

        // Ver listado
        binding.btnGoList.setOnClickListener {
            findNavController().navigate(R.id.action_register_to_list)
        }

        // Permiso galería (demo)
        binding.btnAskPermission.setOnClickListener {
            galleryPermissionLauncher.launch(Permissions.galleryPermissions())
        }
    }

    private fun openDatePicker() {
        val cal = Calendar.getInstance()
        val parts = binding.etDate.text?.toString()?.split("/")
        if (parts?.size == 3) {
            val d = parts[0].toIntOrNull() ?: cal.get(Calendar.DAY_OF_MONTH)
            val m = (parts[1].toIntOrNull() ?: (cal.get(Calendar.MONTH) + 1)) - 1
            val y = parts[2].toIntOrNull() ?: cal.get(Calendar.YEAR)
            cal.set(y, m, d)
        }
        val year = cal.get(Calendar.YEAR)
        val month = cal.get(Calendar.MONTH)
        val day = cal.get(Calendar.DAY_OF_MONTH)

        DatePickerDialog(requireContext(), { _, y, m, d ->
            val dd = d.toString().padStart(2, '0')
            val mm = (m + 1).toString().padStart(2, '0')
            binding.etDate.setText("$dd/$mm/$y") // DD/MM/YYYY
        }, year, month, day).show()
    }

    private fun openTimePicker() {
        val cal = Calendar.getInstance()
        val parts = binding.etTime.text?.toString()?.split(":")
        if (parts?.size == 2) {
            val h = parts[0].toIntOrNull() ?: cal.get(Calendar.HOUR_OF_DAY)
            val min = parts[1].toIntOrNull() ?: cal.get(Calendar.MINUTE)
            cal.set(Calendar.HOUR_OF_DAY, h)
            cal.set(Calendar.MINUTE, min)
        }
        val hour = cal.get(Calendar.HOUR_OF_DAY)
        val minute = cal.get(Calendar.MINUTE)
        val is24h = DateFormat.is24HourFormat(requireContext())

        TimePickerDialog(requireContext(), { _: TimePicker, h: Int, m: Int ->
            val hh = h.toString().padStart(2, '0')
            val mm = m.toString().padStart(2, '0')
            binding.etTime.setText("$hh:$mm") // HH:mm
        }, hour, minute, is24h).show()
    }

    override fun onStart() { super.onStart(); android.util.Log.d("RegisterFragment", "onStart") }
    override fun onResume() { super.onResume(); android.util.Log.d("RegisterFragment", "onResume") }
    override fun onPause() { super.onPause(); android.util.Log.d("RegisterFragment", "onPause") }
    override fun onStop() { super.onStop(); android.util.Log.d("RegisterFragment", "onStop") }
    override fun onDestroyView() { _binding = null; super.onDestroyView() }
    override fun onDestroy() { super.onDestroy(); android.util.Log.d("RegisterFragment", "onDestroy") }
}

