window.adsbygoogle = window.adsbygoogle || [];
var adBreak = adConfig = function (o) {
  window.adsbygoogle.push(o);
};

adConfig({
  preloadAdBreaks: 'on',
  sound: 'on'
});

function showRoundEndAd(onDone) {
  var finished = false;
  function completeOnce() {
    if (finished) return;
    finished = true;
    if (typeof onDone === 'function') {
      onDone();
    }
  }

  if (typeof adBreak !== 'function') {
    completeOnce();
    return;
  }

  adBreak({
    type: 'next',
    name: 'blade_fruit_round_end',
    beforeAd: function () {
      // Pause game loop and mute sound effects
    },
    afterAd: function () {
      // Resume game loop and restore sound effects
    },
    adBreakDone: function () {
      completeOnce();
    }
  });
}

function offerExtraLifeAd(grantExtraLife, onDecline) {
  var settled = false;

  function triggerGrant() {
    if (settled) return;
    settled = true;
    if (typeof grantExtraLife === 'function') {
      grantExtraLife();
    }
  }

  function triggerDecline() {
    if (settled) return;
    settled = true;
    if (typeof onDecline === 'function') {
      onDecline();
    }
  }

  if (typeof adBreak !== 'function') {
    triggerDecline();
    return;
  }

  adBreak({
    type: 'reward',
    name: 'blade_fruit_extra_life',
    beforeReward: function (showAdFn) {
      // Later you can show a "Watch ad for 1 extra life?" UI and call showAdFn() on tap
      showAdFn();
    },
    adViewed: function () {
      triggerGrant();
    },
    adDismissed: function () {
      triggerDecline();
    },
    adComplete: function () {
      // Optional cleanup after reward finishes
    }
  });
}
