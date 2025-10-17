package cl.unab.evaluacion_modulo5.ui.list

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import cl.unab.evaluacion_modulo5.data.ActivityItem
import cl.unab.evaluacion_modulo5.databinding.FragmentListBinding
import cl.unab.evaluacion_modulo5.ui.detail.DetailActivity
import cl.unab.evaluacion_modulo5.vm.MainViewModel

class ListFragment : Fragment() {

    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by activityViewModels()
    private lateinit var adapter: ActivityAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        adapter = ActivityAdapter { openDetail(it) }
        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter

        viewModel.activities.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
            binding.tvEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun openDetail(item: ActivityItem) {
        val i = Intent(requireContext(), DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_NAME, item.name)
            putExtra(DetailActivity.EXTRA_DATE, item.date)
            putExtra(DetailActivity.EXTRA_TIME, item.time)
            putExtra(DetailActivity.EXTRA_DESC, item.description)
        }
        startActivity(i)
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }

    override fun onStart() { super.onStart(); android.util.Log.d("ListFragment", "onStart") }
    override fun onResume() { super.onResume(); android.util.Log.d("ListFragment", "onResume") }
    override fun onPause() { super.onPause(); android.util.Log.d("ListFragment", "onPause") }
    override fun onStop() { super.onStop(); android.util.Log.d("ListFragment", "onStop") }
    override fun onDestroy() { super.onDestroy(); android.util.Log.d("ListFragment", "onDestroy") }


}

