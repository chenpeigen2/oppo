package com.coui.appcompat.card;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUICardButtonPreference extends COUIPressFeedbackJumpPreference {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public /* synthetic */ COUICardButtonPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.couiJumpPreferenceStyle : i, 0);
    }

    @Override // com.coui.appcompat.card.COUIPressFeedbackJumpPreference, com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.itemView.setForceDarkAllowed(false);
        TextView textView = (TextView) preferenceViewHolder.findViewById(android.R.id.title);
        COUICardButtonPreference$$ExternalSyntheticLambda0 cOUICardButtonPreference$$ExternalSyntheticLambda0 = new COUICardButtonPreference$$ExternalSyntheticLambda0();
        cOUICardButtonPreference$$ExternalSyntheticLambda0.f$0 = this;
        cOUICardButtonPreference$$ExternalSyntheticLambda0.f$1 = textView;
        VarHandle.storeStoreFence();
        textView.post(cOUICardButtonPreference$$ExternalSyntheticLambda0);
    }

    public COUICardButtonPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public COUICardButtonPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public COUICardButtonPreference(Context context) {
        this(context, null, 0, 14, 0);
    }

    public COUICardButtonPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        setLayoutResource(R.layout.coui_component_card_button_preference);
    }
}
