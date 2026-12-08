package live.shahin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class IntroAdapter(
    isFaLang: Boolean,
    private val actionPre: () -> Unit,
    private val actionNext: () -> Unit
) :
    RecyclerView.Adapter<IntroAdapter.IntroVH>() {

    private val items = listOf(
        IntroItem(
            R.string.intro_title_1,
            R.string.intro_desc_1,
            R.drawable.no_1,
            if (isFaLang) R.drawable.bg_intro_3 else R.drawable.bg_intro_1
        ),
        IntroItem(
            R.string.intro_title_2,
            R.string.intro_desc_2,
            R.drawable.no_2,
            R.drawable.bg_intro_2
        ),
        IntroItem(
            R.string.intro_title_3,
            R.string.intro_desc_3,
            R.drawable.no_3,
            if (isFaLang) R.drawable.bg_intro_1 else R.drawable.bg_intro_3
        )
    )

    override fun getItemViewType(position: Int) = if (position == 1) 0 else 1

    inner class IntroVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title = itemView.findViewById<TextView>(R.id.textView7)
        private val desc = itemView.findViewById<TextView>(R.id.textView8)
        private val image = itemView.findViewById<ImageView>(R.id.imageView5)
        private val bg = itemView.findViewById<ImageView>(R.id.iv_bg)
        private val pre = itemView.findViewById<View>(R.id.v_pre)
        private val next = itemView.findViewById<View>(R.id.v_next)

        fun bind(item: IntroItem) {
            val context = title.context
            image.setImageResource(item.imgRes)
            title.text = context.getString(item.titleRes)
            desc.text = context.getString(item.descRes)
            bg.setBackgroundResource(item.bgRes)
            pre.setOnClickListener { actionPre.invoke() }
            next.setOnClickListener { actionNext.invoke() }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IntroVH {
        val view = LayoutInflater.from(parent.context)
            .inflate(
                if (viewType == 0) R.layout.fragment_intro_2 else R.layout.fragment_intro_1,
                parent,
                false
            )
        return IntroVH(view)
    }

    override fun onBindViewHolder(holder: IntroVH, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}

data class IntroItem(val titleRes: Int, val descRes: Int, val imgRes: Int, val bgRes: Int)

