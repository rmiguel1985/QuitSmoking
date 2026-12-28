// Quit date: January 1, 2011, 00:00 local time
// Cigarettes per day: 20 | Minutes per cigarette: 5 | Cost per cigarette: 0.35

var quitDate = new Date(2011, 0, 1, 0, 0, 0);
var now = new Date();
// Fractional: the app counts today's partial day too
var totalDays = (now.getTime() - quitDate.getTime()) / 86400000;

// Saved cigarettes: cigs_per_day × total_days, rounded (displayed as plain Int)
output.expectedCigs = String(Math.round(20 * totalDays));

// Saved time in hours, shown with grouping and up to 2 decimals (e.g. "9,734.6 h").
// Decimals change every few minutes, so only the whole hours are matched exactly.
var hours = String(Math.floor((5 * 20 * totalDays) / 60)).replace(/\B(?=(\d{3})+$)/g, ",");
output.expectedTime = hours + "([.][0-9]{1,2})? h";

// Years since quit — matches kotlinx-datetime periodUntil().years
// Quit date is Jan 1, so every day of any year is past the anniversary.
// Simple subtraction is always correct.
output.expectedYears = String(now.getFullYear() - 2011);
