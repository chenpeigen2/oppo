package com.oplus.systemui.statusbar.widget;

import android.content.res.Resources;
import android.view.View;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.statusbar.controller.SystemPromptController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SystemPromptViewController extends ViewController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SystemPromptViewController";
    private final ConfigurationController configurationController;
    private final SystemPromptController systemPromptController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.widget.SystemPromptViewController$init$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ SystemPromptViewController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, SystemPromptViewController.TAG, "onClick", null, 8);
            this.this$0.systemPromptController.handleClick();
        }
    }

    public SystemPromptViewController(SystemPromptController systemPromptController, ConfigurationController configurationController, SystemPromptView systemPromptView) {
        super(systemPromptView);
        this.systemPromptController = systemPromptController;
        this.configurationController = configurationController;
    }

    @Override // com.android.systemui.util.ViewController
    public final void init() throws Resources.NotFoundException {
        super.init();
        this.systemPromptController.delayUpdatePromptIcon();
        SystemPromptView systemPromptView = (SystemPromptView) this.mView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        systemPromptView.setOnClickListener(anonymousClass1);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.systemPromptController.addCallback((SystemPromptController.IconVisibleChange) this.mView);
        this.configurationController.addCallback(this.mView);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.systemPromptController.removeCallback((SystemPromptController.IconVisibleChange) this.mView);
        this.configurationController.removeCallback(this.mView);
        ((SystemPromptView) this.mView).setAccessibilityDelegate(null);
    }
}
