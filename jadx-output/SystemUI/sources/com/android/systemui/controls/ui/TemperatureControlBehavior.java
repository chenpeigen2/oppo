package com.android.systemui.controls.ui;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.service.controls.Control;
import android.service.controls.templates.ControlTemplate;
import android.service.controls.templates.TemperatureControlTemplate;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.controls.ui.ControlViewHolder;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TemperatureControlBehavior implements Behavior {
    public Drawable clipLayer;
    public Control control;
    public ControlViewHolder cvh;
    private Behavior subBehavior;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.TemperatureControlBehavior$bind$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ TemperatureControlTemplate $template;
        public /* synthetic */ TemperatureControlBehavior this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.getCvh().getControlActionCoordinator().touch(this.this$0.getCvh(), this.$template.getTemplateId(), this.this$0.getControl());
        }
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public void bind(ControlWithState controlWithState, int i) throws Resources.NotFoundException {
        Control control = controlWithState.getControl();
        control.getClass();
        setControl(control);
        ControlViewHolder cvh = getCvh();
        CharSequence statusText = getControl().getStatusText();
        ControlViewHolder.Companion companion = ControlViewHolder.Companion;
        cvh.setStatusText(statusText, false);
        setClipLayer(((LayerDrawable) getCvh().getLayout().getBackground()).findDrawableByLayerId(R.id.clip_layer));
        TemperatureControlTemplate temperatureControlTemplate = (TemperatureControlTemplate) getControl().getControlTemplate();
        int currentActiveMode = temperatureControlTemplate.getCurrentActiveMode();
        ControlTemplate template = temperatureControlTemplate.getTemplate();
        if (!Intrinsics.areEqual(template, ControlTemplate.getNoTemplateObject()) && !Intrinsics.areEqual(template, ControlTemplate.getErrorTemplate())) {
            this.subBehavior = getCvh().bindBehavior(this.subBehavior, getCvh().findBehaviorClass(getControl().getStatus(), template, getControl().getDeviceType()), currentActiveMode);
            return;
        }
        boolean z = (currentActiveMode == 0 || currentActiveMode == 1) ? false : true;
        getClipLayer().setLevel(z ? StageCoordinatorExt.MIRAGE_ID_BASE : 0);
        getCvh().applyRenderInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(currentActiveMode, z, true);
        ViewGroup layout = getCvh().getLayout();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$template = temperatureControlTemplate;
        VarHandle.storeStoreFence();
        layout.setOnClickListener(anonymousClass1);
    }

    public final Drawable getClipLayer() {
        Drawable drawable = this.clipLayer;
        if (drawable != null) {
            return drawable;
        }
        return null;
    }

    public final Control getControl() {
        Control control = this.control;
        if (control != null) {
            return control;
        }
        return null;
    }

    public final ControlViewHolder getCvh() {
        ControlViewHolder controlViewHolder = this.cvh;
        if (controlViewHolder != null) {
            return controlViewHolder;
        }
        return null;
    }

    public final Behavior getSubBehavior() {
        return this.subBehavior;
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public void initialize(ControlViewHolder controlViewHolder) {
        setCvh(controlViewHolder);
    }

    public final void setClipLayer(Drawable drawable) {
        this.clipLayer = drawable;
    }

    public final void setControl(Control control) {
        this.control = control;
    }

    public final void setCvh(ControlViewHolder controlViewHolder) {
        this.cvh = controlViewHolder;
    }

    public final void setSubBehavior(Behavior behavior) {
        this.subBehavior = behavior;
    }
}
