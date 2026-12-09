class Solution(object):
    def shipWithinDays(self, weights, days):
        """
        :type weights: List[int]
        :type days: int
        :rtype: int
        """
        def can_ship(capacity):
            days_used = 1
            current_load = 0
            
            for w in weights:
                if current_load + w > capacity:
                    days_used += 1
                    current_load = 0
                current_load += w
                
            return days_used <= days

        left = max(weights)
        right = sum(weights)
        
        while left < right:
            mid = left + (right - left) // 2
            
            if can_ship(mid):
                right = mid
            else:
                left = mid + 1
        return left