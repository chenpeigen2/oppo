package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import com.android.systemui.statusbar.commandline.SingleArgParam;
import com.android.systemui.statusbar.notification.stack.domain.interactor.BundleOnboardingInteractor;
import com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OnboardingAffordanceCommands implements CoreStartable {
    private final BundleOnboardingInteractor bundleOnboardingInteractor;
    private final CommandRegistry commandRegistry;
    private final SummarizationOnboardingInteractor summarizationOnboardingInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Command extends ParseableCommand {
        public static final /* synthetic */ KProperty[] $$delegatedProperties;
        private final SingleArgParam target$delegate;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Command.class, "target", "getTarget()Lcom/android/systemui/statusbar/notification/stack/OnboardingAffordanceCommands$Target;", 0);
            Reflection.factory.getClass();
            $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        }

        public Command() {
            super("restore_onboarding", "Restores a dismissed notification onboarding affordance.");
            this.target$delegate = required(param("target", HangViewsConstants.JSON_ITEM_TOTAL_AMOUNT, "Which onboarding affordance to restore. One of \"bundles\" or \"summaries\".", OnboardingAffordanceCommands$Command$target$2.INSTANCE));
        }

        private final Target getTarget() {
            return (Target) this.target$delegate.getValue(this, $$delegatedProperties[0]);
        }

        @Override // com.android.systemui.statusbar.commandline.ParseableCommand
        public void execute(PrintWriter printWriter) {
            int iOrdinal = getTarget().ordinal();
            OnboardingAffordanceCommands onboardingAffordanceCommands = OnboardingAffordanceCommands.this;
            if (iOrdinal == 0) {
                onboardingAffordanceCommands.bundleOnboardingInteractor.resurrectOnboarding();
            } else if (iOrdinal == 1) {
                onboardingAffordanceCommands.summarizationOnboardingInteractor.resurrectOnboarding();
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class Target {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Target[] $VALUES;
        public static final Target Bundle;
        public static final Target Summarization;

        static {
            Target target = new Target("Bundle", 0);
            Bundle = target;
            Target target2 = new Target("Summarization", 1);
            Summarization = target2;
            Target[] targetArr = {target, target2};
            $VALUES = targetArr;
            $ENTRIES = EnumEntriesKt.enumEntries(targetArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Target valueOf(String str) {
            return (Target) Enum.valueOf(Target.class, str);
        }

        public static Target[] values() {
            return (Target[]) $VALUES.clone();
        }
    }

    public OnboardingAffordanceCommands(CommandRegistry commandRegistry, BundleOnboardingInteractor bundleOnboardingInteractor, SummarizationOnboardingInteractor summarizationOnboardingInteractor) {
        this.commandRegistry = commandRegistry;
        this.bundleOnboardingInteractor = bundleOnboardingInteractor;
        this.summarizationOnboardingInteractor = summarizationOnboardingInteractor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CommandRegistry commandRegistry = this.commandRegistry;
        OnboardingAffordanceCommands$$ExternalSyntheticLambda0 onboardingAffordanceCommands$$ExternalSyntheticLambda0 = new OnboardingAffordanceCommands$$ExternalSyntheticLambda0();
        onboardingAffordanceCommands$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("restore_onboarding", onboardingAffordanceCommands$$ExternalSyntheticLambda0);
    }
}
