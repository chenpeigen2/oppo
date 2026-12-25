package com.android.systemui.statusbar.notification.row;

import android.R;
import android.app.NotificationChannel;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.settingslib.Utils;
import com.google.android.material.materialswitch.MaterialSwitch;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChannelRow extends LinearLayout {
    private NotificationChannel channel;
    public TextView channelDescription;
    public TextView channelName;
    public ChannelEditorDialogController controller;
    public boolean gentle;
    public final int highlightColor;

    /* renamed from: switch, reason: not valid java name */
    public MaterialSwitch f109switch;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.ChannelRow$onFinishInflate$1, reason: invalid class name */
    public final class AnonymousClass1 implements CompoundButton.OnCheckedChangeListener {
        public /* synthetic */ ChannelRow this$0;

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            int originalImportance;
            NotificationChannel channel = this.this$0.getChannel();
            if (channel != null) {
                ChannelEditorDialogController controller = this.this$0.getController();
                if (z) {
                    originalImportance = channel.getOriginalImportance();
                    if (originalImportance < 2) {
                        originalImportance = 2;
                    }
                } else {
                    originalImportance = 0;
                }
                controller.proposeEditForChannel(channel, originalImportance);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.ChannelRow$onFinishInflate$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ ChannelRow this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaterialSwitch materialSwitch = this.this$0.f109switch;
            if (materialSwitch == null) {
                materialSwitch = null;
            }
            materialSwitch.toggle();
        }
    }

    public ChannelRow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.highlightColor = Utils.getColorAttrDefaultColor(R.attr.colorControlHighlight, 0, getContext());
    }

    public final NotificationChannel getChannel() {
        return this.channel;
    }

    public final ChannelEditorDialogController getController() {
        ChannelEditorDialogController channelEditorDialogController = this.controller;
        if (channelEditorDialogController != null) {
            return channelEditorDialogController;
        }
        return null;
    }

    public final boolean getGentle() {
        return this.gentle;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.channelName = (TextView) requireViewById(com.android.systemui.R.id.channel_name);
        this.channelDescription = (TextView) requireViewById(com.android.systemui.R.id.channel_description);
        MaterialSwitch materialSwitch = (MaterialSwitch) requireViewById(com.android.systemui.R.id.material_toggle);
        this.f109switch = materialSwitch;
        if (materialSwitch == null) {
            materialSwitch = null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        materialSwitch.setOnCheckedChangeListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(anonymousClass2);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setChannel(android.app.NotificationChannel r7) {
        /*
            r6 = this;
            r6.channel = r7
            r0 = 0
            if (r7 == 0) goto La
            int r7 = r7.getImportance()
            goto Lb
        La:
            r7 = r0
        Lb:
            r1 = -1000(0xfffffffffffffc18, float:NaN)
            r2 = 1
            if (r7 == r1) goto L15
            r1 = 3
            if (r7 >= r1) goto L15
            r7 = r2
            goto L16
        L15:
            r7 = r0
        L16:
            r6.gentle = r7
            android.app.NotificationChannel r7 = r6.channel
            if (r7 != 0) goto L1d
            return
        L1d:
            android.widget.TextView r1 = r6.channelName
            r3 = 0
            if (r1 != 0) goto L23
            r1 = r3
        L23:
            java.lang.CharSequence r4 = r7.getName()
            if (r4 != 0) goto L2b
            java.lang.String r4 = ""
        L2b:
            r1.setText(r4)
            java.lang.String r1 = r7.getGroup()
            if (r1 == 0) goto L44
            android.widget.TextView r4 = r6.channelDescription
            if (r4 != 0) goto L39
            r4 = r3
        L39:
            com.android.systemui.statusbar.notification.row.ChannelEditorDialogController r5 = r6.getController()
            java.lang.CharSequence r1 = r5.groupNameForId(r1)
            r4.setText(r1)
        L44:
            java.lang.String r1 = r7.getGroup()
            if (r1 == 0) goto L63
            android.widget.TextView r1 = r6.channelDescription
            if (r1 != 0) goto L4f
            r1 = r3
        L4f:
            java.lang.CharSequence r1 = r1.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L5a
            goto L63
        L5a:
            android.widget.TextView r1 = r6.channelDescription
            if (r1 != 0) goto L5f
            r1 = r3
        L5f:
            r1.setVisibility(r0)
            goto L6d
        L63:
            android.widget.TextView r1 = r6.channelDescription
            if (r1 != 0) goto L68
            r1 = r3
        L68:
            r4 = 8
            r1.setVisibility(r4)
        L6d:
            com.google.android.material.materialswitch.MaterialSwitch r1 = r6.f109switch
            if (r1 != 0) goto L72
            r1 = r3
        L72:
            int r7 = r7.getImportance()
            if (r7 == 0) goto L79
            r0 = r2
        L79:
            r1.setChecked(r0)
            com.google.android.material.materialswitch.MaterialSwitch r7 = r6.f109switch
            if (r7 != 0) goto L81
            r7 = r3
        L81:
            android.widget.TextView r0 = r6.channelDescription
            if (r0 != 0) goto L86
            r0 = r3
        L86:
            java.lang.CharSequence r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            android.widget.TextView r1 = r6.channelName
            if (r0 == 0) goto L9b
            if (r1 != 0) goto L95
            goto L96
        L95:
            r3 = r1
        L96:
            java.lang.CharSequence r6 = r3.getText()
            goto Lc0
        L9b:
            if (r1 != 0) goto L9e
            r1 = r3
        L9e:
            java.lang.CharSequence r0 = r1.getText()
            android.widget.TextView r6 = r6.channelDescription
            if (r6 != 0) goto La7
            goto La8
        La7:
            r3 = r6
        La8:
            java.lang.CharSequence r6 = r3.getText()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r6 = r1.toString()
        Lc0:
            r7.setContentDescription(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.ChannelRow.setChannel(android.app.NotificationChannel):void");
    }

    public final void setController(ChannelEditorDialogController channelEditorDialogController) {
        this.controller = channelEditorDialogController;
    }

    public final void setGentle(boolean z) {
        this.gentle = z;
    }
}
