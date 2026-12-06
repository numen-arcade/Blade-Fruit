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
