package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.google.android.material.materialswitch.MaterialSwitch;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppControlView extends LinearLayout {
    public TextView channelName;
    public ImageView iconView;

    /* renamed from: switch, reason: not valid java name */
    public MaterialSwitch f108switch;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.AppControlView$onFinishInflate$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ AppControlView this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.getSwitch().toggle();
        }
    }

    public AppControlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final TextView getChannelName() {
        TextView textView = this.channelName;
        if (textView != null) {
            return textView;
        }
        return null;
    }

    public final ImageView getIconView() {
        ImageView imageView = this.iconView;
        if (imageView != null) {
            return imageView;
        }
        return null;
    }

    public final MaterialSwitch getSwitch() {
        MaterialSwitch materialSwitch = this.f108switch;
        if (materialSwitch != null) {
            return materialSwitch;
        }
        return null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        setIconView((ImageView) requireViewById(R.id.icon));
        setChannelName((TextView) requireViewById(R.id.app_name));
        setSwitch((MaterialSwitch) requireViewById(R.id.material_toggle));
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(anonymousClass1);
    }

    public final void setChannelName(TextView textView) {
        this.channelName = textView;
    }

    public final void setIconView(ImageView imageView) {
        this.iconView = imageView;
    }

    public final void setSwitch(MaterialSwitch materialSwitch) {
        this.f108switch = materialSwitch;
    }
}
