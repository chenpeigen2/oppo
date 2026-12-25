package com.oplus.flashback.seedling;

import com.oplus.pantanal.seedling.bean.SeedlingCard;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SeedlingDataController {
    public static final Companion Companion = new Companion();
    private static final Lazy INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.flashback.seedling.SeedlingDataController$Companion$INSTANCE$2
        @Override // kotlin.jvm.functions.Function0
        public final SeedlingDataController invoke() {
            return new SeedlingDataController();
        }
    });
    private SeedlingCard card;
    private String cardId;
    private JSONObject jsonObject;
    private JSONObject latestMsgSwiggy;
    private JSONObject latestMsgZomato;
    public boolean status;
    public boolean statusSwiggy;
    public boolean statusZomato;
    public int cardSize = 7;
    private final HashSet<SeedlingCard> cardContainerZomato = new HashSet<>();
    private final HashSet<SeedlingCard> cardContainerSwiggy = new HashSet<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SeedlingDataController getINSTANCE() {
            return (SeedlingDataController) SeedlingDataController.INSTANCE$delegate.getValue();
        }
    }

    public final SeedlingCard getCard() {
        return this.card;
    }

    public final HashSet<SeedlingCard> getCardContainerSwiggy() {
        return this.cardContainerSwiggy;
    }

    public final HashSet<SeedlingCard> getCardContainerZomato() {
        return this.cardContainerZomato;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final int getCardSize() {
        return this.cardSize;
    }

    public final JSONObject getJsonObject() {
        return this.jsonObject;
    }

    public final JSONObject getLatestMsgSwiggy() {
        return this.latestMsgSwiggy;
    }

    public final JSONObject getLatestMsgZomato() {
        return this.latestMsgZomato;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public final boolean getStatusSwiggy() {
        return this.statusSwiggy;
    }

    public final boolean getStatusZomato() {
        return this.statusZomato;
    }

    public final void setCard(SeedlingCard seedlingCard) {
        this.card = seedlingCard;
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setCardSize(int i) {
        this.cardSize = i;
    }

    public final void setJsonObject(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
    }

    public final void setLatestMsgSwiggy(JSONObject jSONObject) {
        this.latestMsgSwiggy = jSONObject;
    }

    public final void setLatestMsgZomato(JSONObject jSONObject) {
        this.latestMsgZomato = jSONObject;
    }

    public final void setStatus(boolean z) {
        this.status = z;
    }

    public final void setStatusSwiggy(boolean z) {
        this.statusSwiggy = z;
    }

    public final void setStatusZomato(boolean z) {
        this.statusZomato = z;
    }
}
