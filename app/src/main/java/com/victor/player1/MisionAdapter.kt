package com.victor.player1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.PopupMenu
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.victor.player1.databinding.ItemMisionBinding

class MisionViewHolder(
    private val b: ItemMisionBinding
) : RecyclerView.ViewHolder(b.root) {

    fun bind(
        m: Mision,
        onClick: (Mision) -> Unit,
        onEdit: (Mision) -> Unit,
        onDelete: (Mision) -> Unit
    ) {
        val ctx = b.root.context

        b.tvEmoji.text = m.emoji
        b.tvTitol.text = m.titol
        b.tvDescripcio.text = m.descripcio

        b.tvProgres.text = ctx.getString(
            R.string.missio_progres_fmt,
            m.progres,
            m.objectiu
        )

        b.tvXp.text = ctx.getString(
            R.string.missions_recompensa_xp_fmt,
            m.xp
        )

        b.tvMonedes.text = ctx.getString(
            R.string.missions_recompensa_moneda_fmt,
            m.monedes
        )

        b.progressMissio.max = 100

        val percentatge = if (m.objectiu > 0) {
            (m.progres * 100 / m.objectiu).coerceIn(0, 100)
        } else {
            0
        }

        b.progressMissio.progress = percentatge

        b.progressMissio.contentDescription = ctx.getString(
            R.string.missio_progres_descripcio,
            m.progres,
            m.objectiu
        )

        val (textRes, colorRes) = when (m.estat) {
            Estat.PENDENT ->
                R.string.missions_estat_pendent to R.color.status_pending

            Estat.EN_PROGRES ->
                R.string.missions_estat_progres to R.color.status_in_progress

            Estat.COMPLETADA ->
                R.string.missions_estat_completada to R.color.status_completed
        }

        b.tvEstat.setText(textRes)
        b.tvEstat.setTextColor(
            ContextCompat.getColor(ctx, colorRes)
        )

        b.root.setOnClickListener {
            onClick(m)
        }

        if (m.creadaPerUsuari) {
            b.btnMissionOptions.visibility = View.VISIBLE

            b.btnMissionOptions.setOnClickListener { view ->
                val popup = PopupMenu(ctx, view)

                popup.menu.add(
                    0,
                    1,
                    0,
                    ctx.getString(R.string.missio_editar)
                )

                popup.menu.add(
                    0,
                    2,
                    1,
                    ctx.getString(R.string.missio_eliminar)
                )

                popup.setOnMenuItemClickListener { item ->
                    when (item.itemId) {
                        1 -> {
                            onEdit(m)
                            true
                        }

                        2 -> {
                            onDelete(m)
                            true
                        }

                        else -> false
                    }
                }

                popup.show()
            }
        } else {
            b.btnMissionOptions.visibility = View.GONE
            b.btnMissionOptions.setOnClickListener(null)
        }
    }
}

class MisionAdapter(
    private val onEdit: (Mision) -> Unit = {},
    private val onDelete: (Mision) -> Unit = {},
    private val onClick: (Mision) -> Unit
) : RecyclerView.Adapter<MisionViewHolder>() {

    private var misions: List<Mision> = emptyList()

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MisionViewHolder {
        val binding = ItemMisionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return MisionViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return misions.size
    }

    override fun onBindViewHolder(
        holder: MisionViewHolder,
        position: Int
    ) {
        holder.bind(
            misions[position],
            onClick,
            onEdit,
            onDelete
        )
    }

    fun updateList(novaLlista: List<Mision>) {
        misions = novaLlista
        notifyDataSetChanged()
    }
}
