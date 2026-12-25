package com.android.systemui.scene.domain.interactor;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.scene.data.model.SceneStack;
import com.android.systemui.scene.data.model.SceneStackKt;
import com.android.systemui.scene.shared.logger.SceneLogger;
import com.android.systemui.scene.shared.model.SceneContainerConfig;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SceneBackInteractor {
    private final MutableStateFlow _backStack;
    private final Flow backScene;
    private final StateFlow backStack;
    private final SceneLogger logger;
    private final SceneContainerConfig sceneContainerConfig;
    private final TableLogBuffer tableLogBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Clear {
        public static final Clear INSTANCE = new Clear();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Clear);
        }

        public final int hashCode() {
            return 1603362783;
        }

        public String toString() {
            return "Clear";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DiffableSceneStack implements Diffable {
        private final SceneStack sceneStack;

        public DiffableSceneStack(SceneStack sceneStack) {
            this.sceneStack = sceneStack;
        }

        @Override // com.android.systemui.log.table.Diffable
        public void logDiffs(DiffableSceneStack diffableSceneStack, TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("backStack", CollectionsKt___CollectionsKt.joinToString$default(SceneStackKt.asIterable(this.sceneStack), null, null, null, new SceneBackInteractor$DiffableSceneStack$$ExternalSyntheticLambda0(), 31));
        }

        @Override // com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Pop {
        public static final Pop INSTANCE = new Pop();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Pop);
        }

        public final int hashCode() {
            return -1987143581;
        }

        public String toString() {
            return "Pop";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Push {
        public static final Push INSTANCE = new Push();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Push);
        }

        public final int hashCode() {
            return -1471902904;
        }

        public String toString() {
            return "Push";
        }
    }

    public SceneBackInteractor(SceneLogger sceneLogger, SceneContainerConfig sceneContainerConfig, TableLogBuffer tableLogBuffer) {
        this.logger = sceneLogger;
        this.sceneContainerConfig = sceneContainerConfig;
        this.tableLogBuffer = tableLogBuffer;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(SceneStackKt.sceneStackOf(new SceneKey[0]));
        this._backStack = MutableStateFlow;
        StateFlow stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.backStack = stateFlowAsStateFlow;
        SceneBackInteractor$special$$inlined$map$1 sceneBackInteractor$special$$inlined$map$1 = new SceneBackInteractor$special$$inlined$map$1();
        sceneBackInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowAsStateFlow;
        VarHandle.storeStoreFence();
        this.backScene = sceneBackInteractor$special$$inlined$map$1;
    }

    public final void addLockscreenToBackStack(String str) {
        updateBackStack(str, new SceneBackInteractor$removeOccludedSceneOnBackStack$1$1(1));
    }

    public final Flow getBackScene() {
        return this.backScene;
    }

    public final StateFlow getBackStack() {
        return this.backStack;
    }

    public final void onSceneChange(SceneKey sceneKey, SceneKey sceneKey2) {
        Object value;
        SceneStack sceneStackPop;
        Object obj;
        if (Intrinsics.areEqual(sceneKey, sceneKey2)) {
            Path$$ExternalSyntheticBUOutline0.m((Object) CursorUtil$$ExternalSyntheticOutline0.m("from == to, from=", sceneKey.getDebugName(), ", to=", sceneKey2.getDebugName()));
            return;
        }
        SceneStack sceneStack = (SceneStack) this.backStack.getValue();
        MutableStateFlow mutableStateFlow = this._backStack;
        do {
            value = mutableStateFlow.getValue();
            sceneStackPop = (SceneStack) value;
            Integer num = this.sceneContainerConfig.getNavigationDistances().get(sceneKey);
            if (num == null) {
                Path$$ExternalSyntheticBUOutline0.m((Object) Bundler$$ExternalSyntheticOutline0.m("No distance mapping for scene \"", sceneKey.getDebugName(), "\"!"));
                return;
            }
            int iIntValue = num.intValue();
            Integer num2 = this.sceneContainerConfig.getNavigationDistances().get(sceneKey2);
            if (num2 == null) {
                Path$$ExternalSyntheticBUOutline0.m((Object) Bundler$$ExternalSyntheticOutline0.m("No distance mapping for scene \"", sceneKey2.getDebugName(), "\"!"));
                return;
            }
            int iIntValue2 = num2.intValue();
            if (iIntValue2 == 0) {
                obj = Clear.INSTANCE;
            } else if (iIntValue2 > iIntValue) {
                obj = Push.INSTANCE;
            } else if (!Intrinsics.areEqual(SceneStackKt.peek(sceneStackPop), sceneKey2)) {
                obj = null;
            } else {
                if (iIntValue2 >= iIntValue) {
                    String debugName = sceneKey.getDebugName();
                    String debugName2 = sceneKey2.getDebugName();
                    StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(iIntValue, "No mapping when from=", debugName, " (distance=", "), to=");
                    sbM4621m.append(debugName2);
                    sbM4621m.append(" (distance=");
                    sbM4621m.append(iIntValue2);
                    sbM4621m.append(")!");
                    throw new IllegalStateException(sbM4621m.toString().toString());
                }
                obj = Pop.INSTANCE;
            }
            if (obj != null) {
                if (obj.equals(Clear.INSTANCE)) {
                    sceneStackPop = SceneStackKt.sceneStackOf(new SceneKey[0]);
                } else if (obj.equals(Push.INSTANCE)) {
                    sceneStackPop = SceneStackKt.push(sceneStackPop, sceneKey);
                } else {
                    if (!obj.equals(Pop.INSTANCE)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return;
                    }
                    sceneStackPop = SceneStackKt.pop(sceneStackPop);
                    if (sceneStackPop == null) {
                        Path$$ExternalSyntheticBUOutline0.m((Object) Bundler$$ExternalSyntheticOutline0.m("Cannot pop ", sceneKey.getDebugName(), " when stack is empty"));
                        return;
                    }
                }
            }
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, sceneStackPop));
        this.logger.logSceneBackStack((SceneStack) this.backStack.getValue(), "scene change");
        this.tableLogBuffer.logDiffs("", new DiffableSceneStack(sceneStack), new DiffableSceneStack((SceneStack) this.backStack.getValue()));
    }

    public final void removeOccludedSceneOnBackStack(String str) {
        updateBackStack(str, new SceneBackInteractor$removeOccludedSceneOnBackStack$1$1(2));
    }

    public final void replaceGoneSceneOnBackStack(String str) {
        SceneKey sceneKey = Scenes.Gone;
        SceneKey sceneKey2 = Scenes.Lockscreen;
        SceneBackInteractor$replaceBottomScene$$inlined$updateBackStackList$1 sceneBackInteractor$replaceBottomScene$$inlined$updateBackStackList$1 = new SceneBackInteractor$replaceBottomScene$$inlined$updateBackStackList$1();
        sceneBackInteractor$replaceBottomScene$$inlined$updateBackStackList$1.$from$inlined = sceneKey;
        sceneBackInteractor$replaceBottomScene$$inlined$updateBackStackList$1.$to$inlined = sceneKey2;
        VarHandle.storeStoreFence();
        updateBackStack(str, sceneBackInteractor$replaceBottomScene$$inlined$updateBackStackList$1);
    }

    public final void replaceLockscreenSceneOnBackStack(String str) {
        SceneKey sceneKey = Scenes.Lockscreen;
        SceneKey sceneKey2 = Scenes.Gone;
        SceneBackInteractor$replaceBottomScene$$inlined$updateBackStackList$1 sceneBackInteractor$replaceBottomScene$$inlined$updateBackStackList$1 = new SceneBackInteractor$replaceBottomScene$$inlined$updateBackStackList$1();
        sceneBackInteractor$replaceBottomScene$$inlined$updateBackStackList$1.$from$inlined = sceneKey;
        sceneBackInteractor$replaceBottomScene$$inlined$updateBackStackList$1.$to$inlined = sceneKey2;
        VarHandle.storeStoreFence();
        updateBackStack(str, sceneBackInteractor$replaceBottomScene$$inlined$updateBackStackList$1);
    }

    public final void updateBackStack(String str, Function1 function1) {
        Object value;
        SceneStack sceneStack = (SceneStack) this.backStack.getValue();
        MutableStateFlow mutableStateFlow = this._backStack;
        do {
            value = mutableStateFlow.getValue();
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, (SceneStack) function1.invoke((SceneStack) value)));
        this.logger.logSceneBackStack((SceneStack) this.backStack.getValue(), str);
        this.tableLogBuffer.logDiffs("", new DiffableSceneStack(sceneStack), new DiffableSceneStack((SceneStack) this.backStack.getValue()));
    }
}
