package com.android.systemui.bouncer.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.android.keyguard.BouncerKeyguardMessageArea;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerMessageView extends LinearLayout {
    private KeyguardMessageAreaController primaryMessage;
    private BouncerKeyguardMessageArea primaryMessageView;
    private KeyguardMessageAreaController secondaryMessage;
    private BouncerKeyguardMessageArea secondaryMessageView;

    public BouncerMessageView(Context context) {
        super(context);
        LinearLayout.inflate(getContext(), R.layout.bouncer_message_view, this);
    }

    public final KeyguardMessageAreaController getPrimaryMessage() {
        return this.primaryMessage;
    }

    public final BouncerKeyguardMessageArea getPrimaryMessageView() {
        return this.primaryMessageView;
    }

    public final KeyguardMessageAreaController getSecondaryMessage() {
        return this.secondaryMessage;
    }

    public final BouncerKeyguardMessageArea getSecondaryMessageView() {
        return this.secondaryMessageView;
    }

    public final void init(KeyguardMessageAreaController.Factory factory) {
        KeyguardMessageAreaController keyguardMessageAreaControllerCreate = factory.create(this.primaryMessageView);
        this.primaryMessage = keyguardMessageAreaControllerCreate;
        keyguardMessageAreaControllerCreate.init();
        KeyguardMessageAreaController keyguardMessageAreaControllerCreate2 = factory.create(this.secondaryMessageView);
        this.secondaryMessage = keyguardMessageAreaControllerCreate2;
        keyguardMessageAreaControllerCreate2.init();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.primaryMessageView = (BouncerKeyguardMessageArea) findViewById(R.id.bouncer_primary_message_area);
        this.secondaryMessageView = (BouncerKeyguardMessageArea) findViewById(R.id.bouncer_secondary_message_area);
        BouncerKeyguardMessageArea bouncerKeyguardMessageArea = this.primaryMessageView;
        if (bouncerKeyguardMessageArea != null) {
            bouncerKeyguardMessageArea.setTypeface(Typeface.create("variable-title-large-emphasized", 0));
        }
        BouncerKeyguardMessageArea bouncerKeyguardMessageArea2 = this.secondaryMessageView;
        if (bouncerKeyguardMessageArea2 != null) {
            bouncerKeyguardMessageArea2.setTypeface(Typeface.create("variable-title-medium-emphasized", 0));
        }
    }

    public final void setPrimaryMessage(KeyguardMessageAreaController keyguardMessageAreaController) {
        this.primaryMessage = keyguardMessageAreaController;
    }

    public final void setPrimaryMessageView(BouncerKeyguardMessageArea bouncerKeyguardMessageArea) {
        this.primaryMessageView = bouncerKeyguardMessageArea;
    }

    public final void setSecondaryMessage(KeyguardMessageAreaController keyguardMessageAreaController) {
        this.secondaryMessage = keyguardMessageAreaController;
    }

    public final void setSecondaryMessageView(BouncerKeyguardMessageArea bouncerKeyguardMessageArea) {
        this.secondaryMessageView = bouncerKeyguardMessageArea;
    }

    public BouncerMessageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LinearLayout.inflate(getContext(), R.layout.bouncer_message_view, this);
    }
}
