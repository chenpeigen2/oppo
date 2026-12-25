package com.google.android.setupdesign;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.view.View;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupcompat.util.WizardManagerHelper;
import com.google.android.setupdesign.util.ThemeHelper;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class GlifLayout$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ GlifLayout$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                GlifLayout glifLayout = (GlifLayout) obj;
                Logger logger = GlifLayout.LOG;
                Activity activityLookupActivityFromContext = PartnerConfigHelper.lookupActivityFromContext(glifLayout.getContext());
                PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(glifLayout.getContext());
                PartnerConfig partnerConfig = PartnerConfig.CONFIG_ASSISTIVE_OPTIONS_PACKAGE_NAME;
                if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
                    String string = PartnerConfigHelper.get(glifLayout.getContext()).getString(glifLayout.getContext(), partnerConfig);
                    Intent intent = new Intent(CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(string, ".", PartnerConfigHelper.get(glifLayout.getContext()).getString(glifLayout.getContext(), PartnerConfig.CONFIG_ASSISTIVE_OPTIONS_ACTIVITY_NAME)));
                    intent.setPackage(string);
                    intent.addFlags(131072);
                    intent.putExtra("firstRun", true);
                    intent.putExtra("isSetupFlow", true);
                    if (activityLookupActivityFromContext != null) {
                        intent.putExtra("theme", ThemeHelper.getSuwDefaultTheme(activityLookupActivityFromContext));
                        Intent intent2 = activityLookupActivityFromContext.getIntent();
                        intent.putExtra("wizardBundle", intent2.getBundleExtra("wizardBundle"));
                        intent.putExtra("pendingActivityMetadata", intent2.getBundleExtra("pendingActivityMetadata"));
                        for (String str : Arrays.asList("firstRun", "deferredSetup", "preDeferredSetup", "portalSetup", "isSetupFlow", "isSuwSuggestedActionFlow")) {
                            intent.putExtra(str, intent2.getBooleanExtra(str, false));
                        }
                        intent.putExtra("suw_lifecycle", intent2.getIntExtra("suw_lifecycle", WizardManagerHelper.SuwLifeCycleEnum.UNKNOWN.value));
                        intent.putExtra("theme", intent2.getStringExtra("theme"));
                        try {
                            activityLookupActivityFromContext.startActivityForResult(intent, 101);
                            break;
                        } catch (ActivityNotFoundException e) {
                            GlifLayout.LOG.e("Activity not found: " + e.getMessage());
                            return;
                        }
                    }
                }
                break;
            default:
                Logger logger2 = GlifLayout.LOG;
                ((Activity) obj).onBackPressed();
                break;
        }
    }
}
