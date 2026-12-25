package com.oplus.systemui.accessibility;

import android.view.View;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.accessibility.OplusMagnificationSettingsEx;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMagnificationSettingsExImpl extends OplusMagnificationSettingsEx {
    public final TextView getMagnificationZoomScaleTextView(View view) {
        if (view != null) {
            return (TextView) view.findViewById(R.id.magnifier_zoom_scale);
        }
        return null;
    }

    @Override // com.android.systemui.accessibility.OplusMagnificationSettingsEx
    public void updateZoomScaleText(float f, View view) {
        String str = String.format(Locale.getDefault(), "✕ %.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        TextView magnificationZoomScaleTextView = getMagnificationZoomScaleTextView(view);
        if (magnificationZoomScaleTextView != null) {
            magnificationZoomScaleTextView.setText(str);
        }
    }
}
