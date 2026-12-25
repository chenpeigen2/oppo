package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter;

import android.content.Context;
import android.graphics.Matrix;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.oplus.anim.EffectiveAnimationView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class FpQuickLaunchGuideAdapter extends RecyclerView.Adapter {
    public final Context mContext;
    public final List mViews = new ArrayList();
    public static final int[] DESC_ID = {R.string.fingerprint_ql_setting_guide_tips_1};
    public static final String[] DATA_FILE_NORMAL = {"icon_fp_ql_guide_setting_animation.json"};
    public static final String[] DATA_FILE_DARK = {"icon_fp_ql_guide_setting_animation_night.json"};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GuideViewHolder extends RecyclerView.ViewHolder {
        public EffectiveAnimationView mAnimationView;
        public TextView mTextView;
    }

    public FpQuickLaunchGuideAdapter(Context context) {
        this.mContext = context;
    }

    public final View getItem(int i) {
        if (((ArrayList) this.mViews).size() <= 0 || ((ArrayList) this.mViews).size() <= i) {
            return null;
        }
        return (View) ((ArrayList) this.mViews).get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        GuideViewHolder guideViewHolder = (GuideViewHolder) viewHolder;
        guideViewHolder.mAnimationView.setCacheComposition(false);
        EffectiveAnimationView effectiveAnimationView = guideViewHolder.mAnimationView;
        effectiveAnimationView.setAnimation(32 == (this.mContext.getResources().getConfiguration().uiMode & 48) ? DATA_FILE_DARK[i] : DATA_FILE_NORMAL[i]);
        effectiveAnimationView.setImageAssetsFolder(File.separator);
        effectiveAnimationView.setRepeatMode(1);
        effectiveAnimationView.setRepeatCount(-1);
        Matrix matrix = new Matrix();
        matrix.setScale(0.335f, 0.335f);
        effectiveAnimationView.setImageMatrix(matrix);
        guideViewHolder.mTextView.setText(DESC_ID[i]);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.fp_ql_guide_view, viewGroup, false);
        this.mViews.add(viewInflate);
        GuideViewHolder guideViewHolder = new GuideViewHolder(viewInflate);
        guideViewHolder.mAnimationView = (EffectiveAnimationView) viewInflate.findViewById(R.id.GuidePicture);
        guideViewHolder.mTextView = (TextView) viewInflate.findViewById(R.id.GuideText);
        return guideViewHolder;
    }
}
