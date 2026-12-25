package com.android.wm.shell.compatui.impl;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.compatui.api.CompatUIComponent;
import com.android.wm.shell.compatui.api.CompatUIComponentFactory;
import com.android.wm.shell.compatui.api.CompatUIComponentIdGenerator;
import com.android.wm.shell.compatui.api.CompatUIComponentRepository;
import com.android.wm.shell.compatui.api.CompatUIComponentState;
import com.android.wm.shell.compatui.api.CompatUIEvent;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.compatui.api.CompatUIInfo;
import com.android.wm.shell.compatui.api.CompatUIRepository;
import com.android.wm.shell.compatui.api.CompatUIRequest;
import com.android.wm.shell.compatui.api.CompatUISharedState;
import com.android.wm.shell.compatui.api.CompatUISharedStateRepository;
import com.android.wm.shell.compatui.api.CompatUISpec;
import com.android.wm.shell.compatui.api.UIComponentItem;
import com.android.wm.shell.repository.GenericRepositoryUtilsKt;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DefaultCompatUIHandler implements CompatUIHandler {
    private final CompatUIComponentRepository compatUIComponentRepository;
    private Consumer<CompatUIEvent> compatUIEventSender;
    private final CompatUIRepository compatUIRepository;
    private final CompatUIComponentFactory componentFactory;
    private final CompatUIComponentIdGenerator componentIdGenerator;
    private final ShellExecutor executor;
    private final CompatUISharedStateRepository sharedStateRepository;

    public DefaultCompatUIHandler(CompatUIRepository compatUIRepository, CompatUIComponentRepository compatUIComponentRepository, CompatUISharedStateRepository compatUISharedStateRepository, CompatUIComponentIdGenerator compatUIComponentIdGenerator, CompatUIComponentFactory compatUIComponentFactory, @ShellMainThread ShellExecutor shellExecutor) {
        this.compatUIRepository = compatUIRepository;
        this.compatUIComponentRepository = compatUIComponentRepository;
        this.sharedStateRepository = compatUISharedStateRepository;
        this.componentIdGenerator = compatUIComponentIdGenerator;
        this.componentFactory = compatUIComponentFactory;
        this.executor = shellExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v18, types: [T, com.android.wm.shell.compatui.api.CompatUIComponent] */
    public static final Unit onCompatInfoChanged$lambda$1(DefaultCompatUIHandler defaultCompatUIHandler, final CompatUIInfo compatUIInfo, final CompatUISpec compatUISpec) {
        final String strGenerateId = defaultCompatUIHandler.componentIdGenerator.generateId(compatUIInfo, compatUISpec);
        compatUISpec.getLog().invoke("Evaluating component " + strGenerateId);
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        UIComponentItem uIComponentItemFind = defaultCompatUIHandler.compatUIComponentRepository.find(strGenerateId);
        ref$ObjectRef.element = uIComponentItemFind != null ? uIComponentItemFind.getComponent() : 0;
        CompatUISharedState compatUISharedStateFind = defaultCompatUIHandler.sharedStateRepository.find(compatUIInfo.getTaskId());
        if (compatUISharedStateFind != null) {
            if (ref$ObjectRef.element == 0) {
                compatUISpec.getLog().invoke("Component " + strGenerateId + " not present");
                if (((Boolean) compatUISpec.getLifecycle().getCreationPredicate().invoke(compatUIInfo, compatUISharedStateFind)).booleanValue()) {
                    compatUISpec.getLog().invoke("Component " + strGenerateId + " should be created");
                    ref$ObjectRef.element = defaultCompatUIHandler.componentFactory.create(compatUISpec, strGenerateId, compatUIInfo);
                    compatUISpec.getLog().invoke("Component " + strGenerateId + " created " + ref$ObjectRef.element);
                    CompatUIComponentState compatUIComponentState = (CompatUIComponentState) compatUISpec.getLifecycle().getStateBuilder().invoke(compatUIInfo, compatUISharedStateFind);
                    compatUISpec.getLog().invoke("Component " + strGenerateId + " initial state " + compatUIComponentState);
                    CompatUIComponentRepository compatUIComponentRepository = defaultCompatUIHandler.compatUIComponentRepository;
                    T t = ref$ObjectRef.element;
                    t.getClass();
                    compatUIComponentRepository.registerUIComponent(strGenerateId, (CompatUIComponent) t, compatUIComponentState);
                    compatUISpec.getLog().invoke("Component " + strGenerateId + " registered");
                    defaultCompatUIHandler.executor.execute(new Runnable() { // from class: com.android.wm.shell.compatui.impl.DefaultCompatUIHandler$onCompatInfoChanged$1$1$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            CompatUIComponent compatUIComponent = ref$ObjectRef.element;
                            compatUIComponent.getClass();
                            compatUIComponent.initLayout(compatUIInfo);
                            compatUISpec.getLog().invoke("Component " + strGenerateId + " layout created");
                            CompatUIComponent compatUIComponent2 = ref$ObjectRef.element;
                            compatUIComponent2.getClass();
                            compatUIComponent2.update(compatUIInfo);
                            compatUISpec.getLog().invoke("Component " + strGenerateId + " updated with " + compatUIInfo);
                        }
                    });
                }
            } else {
                Function3 removalPredicate = compatUISpec.getLifecycle().getRemovalPredicate();
                UIComponentItem uIComponentItemFind2 = defaultCompatUIHandler.compatUIComponentRepository.find(strGenerateId);
                CompatUIComponentState componentState = uIComponentItemFind2 != null ? uIComponentItemFind2.getComponentState() : null;
                if (((Boolean) removalPredicate.invoke(compatUIInfo, compatUISharedStateFind, componentState != null ? componentState : null)).booleanValue()) {
                    compatUISpec.getLog().invoke("Component " + strGenerateId + " should be removed");
                    T t2 = ref$ObjectRef.element;
                    t2.getClass();
                    ((CompatUIComponent) t2).release();
                    compatUISpec.getLog().invoke("Component " + strGenerateId + " released");
                    defaultCompatUIHandler.compatUIComponentRepository.unregisterUIComponent(strGenerateId);
                    compatUISpec.getLog().invoke("Component " + strGenerateId + " removed from registry");
                    compatUISpec.getLifecycle().getOnRemoval().invoke(compatUIInfo, compatUISharedStateFind);
                } else {
                    defaultCompatUIHandler.executor.execute(new Runnable() { // from class: com.android.wm.shell.compatui.impl.DefaultCompatUIHandler$onCompatInfoChanged$1$1$2
                        @Override // java.lang.Runnable
                        public final void run() {
                            CompatUIComponent compatUIComponent = ref$ObjectRef.element;
                            compatUIComponent.getClass();
                            compatUIComponent.update(compatUIInfo);
                            compatUISpec.getLog().invoke("Component " + strGenerateId + " updated with " + compatUIInfo);
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIHandler
    public void onCompatInfoChanged(CompatUIInfo compatUIInfo) {
        CompatUIRepository compatUIRepository = this.compatUIRepository;
        DefaultCompatUIHandler$$ExternalSyntheticLambda0 defaultCompatUIHandler$$ExternalSyntheticLambda0 = new DefaultCompatUIHandler$$ExternalSyntheticLambda0();
        defaultCompatUIHandler$$ExternalSyntheticLambda0.f$0 = this;
        defaultCompatUIHandler$$ExternalSyntheticLambda0.f$1 = compatUIInfo;
        VarHandle.storeStoreFence();
        GenericRepositoryUtilsKt.iterate$default(compatUIRepository, null, defaultCompatUIHandler$$ExternalSyntheticLambda0, 1, null);
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIHandler
    public void sendCompatUIRequest(CompatUIRequest compatUIRequest) {
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIHandler
    public void setCallback(Consumer<CompatUIEvent> consumer) {
        this.compatUIEventSender = consumer;
    }
}
