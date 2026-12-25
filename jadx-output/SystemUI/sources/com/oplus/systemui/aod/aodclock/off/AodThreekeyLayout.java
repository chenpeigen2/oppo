package com.oplus.systemui.aod.aodclock.off;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.systemui.aod.aodclock.constant.AodData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class AodThreekeyLayout extends RelativeLayout {
    public final AodData mAodData;
    public final TextView mTextView;
    public final ImageView mThreeKeyIcon;

    public AodThreekeyLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R.layout.aod_threekey_layout, (ViewGroup) this, true);
        this.mThreeKeyIcon = (ImageView) findViewById(R.id.threekey_icon);
        this.mTextView = (TextView) findViewById(R.id.threekey_text);
        this.mAodData = AodData.getInstance(context);
        setVisibility(4);
    }

    public AodThreekeyLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AodThreekeyLayout(Context context) {
        this(context, null);
    }
}
